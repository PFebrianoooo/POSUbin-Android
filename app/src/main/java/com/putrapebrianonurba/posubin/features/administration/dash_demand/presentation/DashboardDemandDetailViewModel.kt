package com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.constants.CommonError
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.model.cart.request.AddToCartRequest
import com.putrapebrianonurba.posubin.domain.repository.CartRepository
import com.putrapebrianonurba.posubin.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardDemandDetailViewModel @Inject constructor (
    savedStateHandle: SavedStateHandle,
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardDemandDetailUiState())
    val uiState = _uiState.asStateFlow()

    // SAVED STATE
    private val productId = savedStateHandle["id"] ?: 0

    // INIT
    init {
        streamDetail()
    }

    // MAIN FUNCTIONALITY
    fun streamDetail() {
        viewModelScope.launch {
            productRepository.getTileDetail(productId).collect { result ->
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
                            current.copy(selectedTile = result.data)
                        }
                    }
                }
            }
        }
    }

    fun performAddToCart() {
        val values = uiState.value
        if(values.selectedProductToCart == null){
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_SKU_BEFORE.message) }
            return
        }

        viewModelScope.launch {
            cartRepository.addToCart(values.selectedProductToCart).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
                            current.copy(
                                isSelected = false,
                                selectedProductToCart = null,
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
    fun toggleSheet() {
        _uiState.update { current ->
            val isOpening = !current.isSelected
            if (isOpening) {
                current.copy(isSelected = true)
            } else {
                current.copy(
                    isSelected = false,
                    selectedProductToCart = null
                )
            }
        }
    }

    fun onSkuSelected(skuId: Int) {
        _uiState.update { current ->
            val existingQty = current.selectedProductToCart?.quantity ?: ""
            current.copy(
                selectedProductToCart = AddToCartRequest(skuId = skuId, quantity = existingQty)
            )
        }
    }

    fun onQuantityChange(qty: String) {
        _uiState.update { current ->
            val existingSku = current.selectedProductToCart?.skuId ?: 0
            current.copy(
                selectedProductToCart = AddToCartRequest(
                    skuId = existingSku,
                    quantity = qty
                )
            )
        }
    }

    fun resetErrorMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}