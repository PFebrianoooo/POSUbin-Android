package com.putrapebrianonurba.posubin.features.owner.dash_reports.presentation

data class DashboardReportsFeedUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val showDatePicker: Boolean = false,
    val startDate: Long? = null,
    val endDate: Long? = null,
)
