package com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.constants.CommonError
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.repository.CartRepository
import com.putrapebrianonurba.posubin.domain.repository.PurchaseOrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardDemandCartViewModel @Inject constructor(
    private val cartRepository: CartRepository,
    private val purchaseOrderRepository: PurchaseOrderRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardDemandCartUiState())
    val uiState = _uiState.asStateFlow()

    // INIT
    init { streamCart() }

    // MAIN FUNCTIONALITY
    private fun streamCart() {
        viewModelScope.launch {
            cartRepository.getCart().collect { result ->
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
                            current.copy(cart = result.data)
                        }
                    }
                }
            }
        }
    }

    fun performDeleteSku(id: Int) {
        viewModelScope.launch {
            cartRepository.deleteSkuItem(id).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
                            streamCart()
                            current.copy(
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

    fun performIncreaseQty(id: Int) {
        viewModelScope.launch {
            cartRepository.increaseSkuItem(id).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
                            streamCart()
                            current.copy(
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

    fun performDecreaseQty(id: Int) {
        viewModelScope.launch {
            cartRepository.decreaseSkuItem(id).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
                            streamCart()
                            current.copy(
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

    fun performChangeQty(id: Int) {
        val currentQtyString = _uiState.value.skuQtyField[id] ?: return
        val qty = currentQtyString.toIntOrNull() ?: 0

        if (qty < 0) {
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_QTY_MORE_THAN_ONE.message) }
            return
        }

        viewModelScope.launch {
            cartRepository.updateSkuItem(id = id, qty = qty).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
                            streamCart()
                            current.copy(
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

    fun performCheckout() {
        viewModelScope.launch {
            purchaseOrderRepository.createPurchaseOrder().collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
                            streamCart()
                            current.copy(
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

    // OTHER FUNCTIONALITIES
    fun onValueChange(skuId: Int, newValue: String) {
        _uiState.update { current ->
            val newMap = current.skuQtyField.toMutableMap()
            newMap[skuId] = newValue
            current.copy(skuQtyField = newMap)
        }
    }

    fun resetErrorMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}