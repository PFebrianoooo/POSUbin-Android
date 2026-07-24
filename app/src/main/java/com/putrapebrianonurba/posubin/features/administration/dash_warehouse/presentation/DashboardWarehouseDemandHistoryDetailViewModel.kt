package com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.repository.PurchaseOrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardWarehouseDemandHistoryDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val purchaseOrderRepository: PurchaseOrderRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardWarehouseDemandHistoryDetailUiState())
    val uiState= _uiState.asStateFlow()

    private val historyId = savedStateHandle["id"] ?: 0

    // INIT
    init {
        streamDemandHistoryDetail()
    }

    // MAIN FUNCTIONALITY
    private fun streamDemandHistoryDetail() {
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

    // OTHER FUNCTIONALITY
    fun resetErrorMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}
