package com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.constants.CommonError
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.core.utils.common.orEmpty
import com.putrapebrianonurba.posubin.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardDemandEoqViewModel @Inject constructor(
    private val productRepository: ProductRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardDemandEoqUiState())
    val uiState = _uiState.asStateFlow()

    // INIT
    init {
        streamCurrentEoqData()
    }

    // MAIN FUNCTIONALITY
    private fun streamCurrentEoqData() {
        viewModelScope.launch {
            productRepository.getEoqData().collect { result ->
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
                            current.copy(
                                currentOrderingCost = result.data?.orderingCost.orEmpty(),
                                currentHoldingCost = result.data?.holdingCost.orEmpty(),
                                latestDate = result.data?.updatedAt.orEmpty()
                            )
                        }
                    }
                }
            }
        }
    }

    fun performUpdateEoq() {
        val value = _uiState.value
        if (value.orderingCost.isBlank() || value.holdingCost.isBlank()) {
            _uiState.update { it.copy(errorMessage = CommonError.CHOOSE_ORDERING_AND_HOLDING_COST.message) }
            return
        }

        viewModelScope.launch {

        }
    }


    // OTHER FUNCTIONALITY
    fun onOrderingCostChange(newValue: String) {
        _uiState.update { it.copy(orderingCost = newValue) }
    }

    fun onHoldingCostChange(newValue: String) {
        _uiState.update { it.copy(holdingCost = newValue) }
    }

    fun resetErrorMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}