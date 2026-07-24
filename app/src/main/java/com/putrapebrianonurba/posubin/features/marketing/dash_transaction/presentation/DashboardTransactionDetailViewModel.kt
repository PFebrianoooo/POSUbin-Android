package com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.constants.CommonError
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.model.order.request.AddOrderHistoryRequest
import com.putrapebrianonurba.posubin.domain.repository.OrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardTransactionDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val orderRepository: OrderRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardTransactionDetailUiState())
    val uiState= _uiState.asStateFlow()

    private val historyId = savedStateHandle["id"] ?: 0

    // INIT
    init {
        streamOrderHistoryDetail()
    }

    // MAIN FUNCTIONALITY
    private fun streamOrderHistoryDetail() {
        viewModelScope.launch {
            orderRepository.getOrderDetail(historyId).collect { result ->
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

    fun performNewPaymentHistory() {
        val values = uiState.value
        if(values.newPayment == null){
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_NOTE_AND_STATUS.message) }
            return
        }

        viewModelScope.launch {
            orderRepository.patchPaymentHistory(historyId, values.newPayment).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
                            streamOrderHistoryDetail()
                            current.copy(
                                isSelected = false,
                                newPayment = null,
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
                    newPayment = null
                )
            }
        }
    }

    fun onStatusSelected(status: String) {
        _uiState.update { current ->
            val existingNote = current.newPayment?.note ?: ""
            current.copy(
                newPayment = AddOrderHistoryRequest(
                    status = status,
                    note = existingNote
                )
            )
        }
    }

    fun onNoteChange(note: String) {
        _uiState.update { current ->
            val selectedStatus = current.newPayment?.status ?: "COMPLETED"
            current.copy(
                newPayment = AddOrderHistoryRequest(
                    status = selectedStatus,
                    note = note
                )
            )
        }
    }

    fun onProgressDone(): Boolean {
        val value = _uiState.value.selectedDetail
        if (value?.status.equals("COMPLETED")) {
            return false
        } else if (value?.status.equals("WAITING_CONFIRMATION")) {
            return false
        }
        return true
    }

    companion object {
        val paymentStatus = listOf("COMPLETED", "CANCELLED")
    }
}