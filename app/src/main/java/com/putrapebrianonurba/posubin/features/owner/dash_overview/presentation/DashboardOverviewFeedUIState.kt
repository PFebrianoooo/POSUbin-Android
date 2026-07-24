package com.putrapebrianonurba.posubin.features.owner.dash_overview.presentation

import com.putrapebrianonurba.posubin.domain.model.analytics.OverviewAnalytic

data class DashboardOverviewFeedUIState (
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val overview: OverviewAnalytic? = null
)