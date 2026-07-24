package com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.repository.AnalyticsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardCashierAnalyticsViewModel @Inject constructor(
    private val analyticsRepository: AnalyticsRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardCashierAnalyticsUiState())
    val uiState = _uiState.asStateFlow()

    // INIT
    init {
        streamRevenue()
        streamProductSold()
        streamProductPopular()
    }

    // MAIN FUNCTIONALITY
    private fun streamRevenue() {
        viewModelScope.launch {
            analyticsRepository.getRevenueAnalytic().collect { result ->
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
                            current.copy(revenue = result.data ?: emptyList())
                        }
                    }
                }
            }
        }
    }

    private fun streamProductSold() {
        viewModelScope.launch {
            analyticsRepository.getProductSoldAnalytic().collect { result ->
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
                            current.copy(productSold = result.data ?: emptyList())
                        }
                    }
                }
            }
        }
    }

    private fun streamProductPopular() {
        viewModelScope.launch {
            analyticsRepository.getProductPopularAnalytics().collect { result ->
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
                            current.copy(productPopular = result.data ?: emptyList())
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