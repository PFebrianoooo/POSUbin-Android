package com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.constants.CommonError
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.core.utils.common.openPdfFile
import com.putrapebrianonurba.posubin.domain.repository.OrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardTransactionFeedViewModel @Inject constructor(
    private val orderRepository: OrderRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardTransactionFeedUiState())
    val uiState = _uiState.asStateFlow()

    // INIT
    init {
        streamOrderHistories()
    }

    // MAIN FUNCTIONALITY
    private fun streamOrderHistories() {
        viewModelScope.launch {
            orderRepository.getOrders().collect { result ->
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
                            current.copy(orders = result.data ?: emptyList())
                        }
                    }
                }
            }
        }
    }

    fun downloadInvoicePdf(id: Int, context: Context, onDownloadSuccess: () -> Unit) {
        viewModelScope.launch {
            orderRepository.downloadOrderReceipt(id, context).collect { result ->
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

    fun onTogglePaymentProof(payment: String?) {
        _uiState.update { current ->
            current.copy(
                selectedImage = payment,
                isPreviewVisible = true
            )
        }
    }

    fun onClosePreview() {
        _uiState.update { it.copy(isPreviewVisible = false) }
    }

    fun showToast() {
        _uiState.update { it.copy(errorMessage = CommonError.OPENING_RECEIPT.message) }
    }
}