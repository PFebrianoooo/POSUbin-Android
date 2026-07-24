package com.putrapebrianonurba.posubin.features.production.dash_warehouse.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.constants.CommonError
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.repository.InventoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Collections
import javax.inject.Inject

@HiltViewModel
class DashboardWarehouseFeedViewModel @Inject constructor(
    private val inventoryRepository: InventoryRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardWarehouseFeedUiState())
    val uiState = _uiState.asStateFlow()

    // INIT
    init {
        streamWarehouseInventory()
    }

    // MAIN FUNCTIONALITY
    private fun streamWarehouseInventory() {
        viewModelScope.launch {
            inventoryRepository.getWarehouseInventory().collect { result ->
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
                            current.copy(inventories = result.data ?: Collections.emptyList())
                        }
                    }
                }
            }
        }
    }

    fun performIncreaseQty(id: Int) {
        _uiState.update { current ->
            val updatedInventories = current.inventories.map { inventory ->
                inventory.copy(
                    skus = inventory.skus.map { sku ->
                        if (sku.skuId == id) {
                            sku.copy(warehouseStock = sku.warehouseStock + 1)
                        } else sku
                    }
                )
            }
            current.copy(inventories = updatedInventories)
        }

        viewModelScope.launch {
            inventoryRepository.increaseSkuInventoryItem(id).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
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
        _uiState.update { current ->
            val updatedInventories = current.inventories.map { inventory ->
                inventory.copy(
                    skus = inventory.skus.map { sku ->
                        if (sku.skuId == id && sku.warehouseStock > 0) {
                            sku.copy(warehouseStock = sku.warehouseStock - 1)
                        } else sku
                    }
                )
            }
            current.copy(inventories = updatedInventories)
        }

        viewModelScope.launch {
            inventoryRepository.decreaseSkuInventoryItem(id).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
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

        _uiState.update { current ->
            val updatedInventories = current.inventories.map { inventory ->
                inventory.copy(
                    skus = inventory.skus.map { sku ->
                        if (sku.skuId == id) {
                            sku.copy(warehouseStock = qty)
                        } else sku
                    }
                )
            }
            current.copy(inventories = updatedInventories)
        }

        viewModelScope.launch {
            inventoryRepository.updateSkuInventoryItem(id = id, qty = qty).collect { result ->
                _uiState.update { current ->
                    when(result) {
                        is Resource.Success -> {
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

    // OTHER FUNCTIONALITY
    fun onValueChange(skuId: Int, newValue: String) {
        _uiState.update { current ->
            val newMap = current.skuQtyField.toMutableMap()
            newMap[skuId] = newValue
            current.copy(skuQtyField = newMap)
        }
    }

    fun toggleShowOptions(showOptions: Int) {
        _uiState.update { it.copy(showOptions = showOptions) }
    }

    fun resetErrorMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    fun toggleIsEdited() {
        _uiState.update {
            it.copy(
                isEdited = !it.isEdited,
                errorMessage = if (it.isEdited) CommonError.DEFAULT_MODE.message else CommonError.EDITED_MODE.message
            )
        }
    }
}