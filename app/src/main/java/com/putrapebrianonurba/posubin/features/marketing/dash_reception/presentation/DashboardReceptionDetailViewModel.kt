package com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.constants.CommonError
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.model.purchase_order.request.AddPurchaseOrderHistoryRequest
import com.putrapebrianonurba.posubin.domain.repository.PurchaseOrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardReceptionDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val purchaseOrderRepository: PurchaseOrderRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardReceptionDetailUiState())
    val uiState= _uiState.asStateFlow()

    private val historyId = savedStateHandle["id"] ?: 0

    // MAIN FUNCTIONALITY
    fun streamDemandHistoryDetail() {
        viewModelScope.launch {
            purchaseOrderRepository.getPurchaseOrderDetail(historyId).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.NoInternet -> {
                            current.copy(isNoInternet = result.noInternet)
                        }
                        is Resource.Error -> {
                            current.copy(errorMessage = result.message)
                        }
                        is Resource.Loading -> {
                            current.copy(isLoading = result.isLoading)
                        }
                        is Resource.Success -> {
                            current.copy(selectedDetail = result.data)
                        }
                    }
                }
            }
        }
    }

    fun performNewProgress() {
        val values = uiState.value
        if(values.newProgress == null){
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_NOTE_AND_STATUS.message) }
            return
        }

        viewModelScope.launch {
            purchaseOrderRepository.patchPurchaseOrderHistory(historyId, values.newProgress).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
                            streamDemandHistoryDetail()
                            current.copy(
                                isSelected = false,
                                newProgress = null,
                                errorMessage = result.data?.message
                            )
                        }
                        else -> {
                            current.copy(errorMessage = result.message)
                        }
                    }
                }
            }
        }
    }

    // OTHER FUNCTIONALITY
    fun resetErrorMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    fun toggleSheet() {
        _uiState.update { current ->
            if (current.isSelected) {
                current.copy(isSelected = false)
            } else {
                current.copy(
                    isSelected = true,
                    newProgress = null
                )
            }
        }
    }

    fun onStatusSelected(status: String) {
        _uiState.update { current ->
            val existingNote = current.newProgress?.note ?: ""
            current.copy(
                newProgress = AddPurchaseOrderHistoryRequest(
                    status = status,
                    note = existingNote
                )
            )
        }
    }

    fun onNoteChange(note: String) {
        _uiState.update { current ->
            val selectedStatus = current.newProgress?.status ?: "RECEIVED"
            current.copy(
                newProgress = AddPurchaseOrderHistoryRequest(
                    status = selectedStatus,
                    note = note
                )
            )
        }
    }

    fun onProgressDone(): Boolean {
        val value = _uiState.value.selectedDetail
        if (value?.status.equals("RECEIVED")) {
            return false
        } else if (value?.status.equals("REQUESTED")) {
            return false
        } else if (value?.status.equals("IN_PROGRESS")) {
            return false
        }
        return true
    }

    companion object {
        val restockStatus = listOf("RECEIVED")
    }
}