package com.putrapebrianonurba.posubin.features.owner.dash_overview.presentation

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
class DashboardOverviewFeedViewModel @Inject constructor(
    private val analyticsRepository: AnalyticsRepository
): ViewModel() {
    // UI STATE
    private val _uiState = MutableStateFlow(DashboardOverviewFeedUIState())
    val uiState = _uiState.asStateFlow()

    // INIT
    init {
        streamOverview()
    }

    // MAIN FUNCTIONALITY
    fun streamOverview() {
        viewModelScope.launch {
            analyticsRepository.getAnalyticOverview().collect { result ->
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
                            current.copy(overview = result.data)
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