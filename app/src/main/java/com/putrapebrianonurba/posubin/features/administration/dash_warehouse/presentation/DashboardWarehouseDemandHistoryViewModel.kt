package com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.constants.CommonError
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.core.utils.common.openPdfFile
import com.putrapebrianonurba.posubin.domain.repository.PurchaseOrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Collections
import javax.inject.Inject

@HiltViewModel
class DashboardWarehouseDemandHistoryViewModel @Inject constructor(
    private val purchaseOrderRepository: PurchaseOrderRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardWarehouseDemandHistoryUiState())
    val uiState= _uiState.asStateFlow()

    // INIT
    init {
        streamDemandHistory()
    }

    // MAIN FUNCTIONALITY
    private fun streamDemandHistory() {
        viewModelScope.launch {
            purchaseOrderRepository.getPurchaseOrders().collect { result ->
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
                            current.copy(histories = result.data ?: Collections.emptyList())
                        }
                    }
                }
            }
        }
    }

    fun downloadInvoicePdf(id: Int, context: Context, onDownloadSuccess: () -> Unit) {
        viewModelScope.launch {
            purchaseOrderRepository.downloadPurchaseOrderReceipt(id, context).collect { result ->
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
                            result.data?.let { file ->
                                context.openPdfFile(
                                    file = file,
                                    exceptionFallback = { onDownloadSuccess() }
                                )
                            }
                            current.copy(errorMessage = CommonError.SUCCESS_DOWNLOAD_DOCUMENT.message)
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

    fun showToast() {
        _uiState.update { it.copy(errorMessage = CommonError.OPENING_RECEIPT.message) }
    }
}