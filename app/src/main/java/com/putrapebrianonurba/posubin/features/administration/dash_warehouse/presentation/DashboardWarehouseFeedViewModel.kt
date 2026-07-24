package com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.repository.InventoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Collections.emptyList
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
                            current.copy(inventories = result.data ?: emptyList())
                        }
                    }
                }
            }
        }
    }

    // OTHER FUNCTIONALITIES
    fun toggleShowOptions(showOptions: Int) {
     _uiState.update { it.copy(showOptions = showOptions) }
    }

    fun resetErrorMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }

}