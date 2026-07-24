package com.putrapebrianonurba.posubin.features.administration.dash_store.presentation

import com.putrapebrianonurba.posubin.domain.model.analytics.ProductPopularAnalytic
import com.putrapebrianonurba.posubin.domain.model.analytics.ProductSoldAnalytic
import com.putrapebrianonurba.posubin.domain.model.analytics.RevenueAnalytic

data class DashboardStoreAnalyticsUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val revenue: List<RevenueAnalytic> = emptyList(),
    val productSold: List<ProductSoldAnalytic> = emptyList(),
    val productPopular: List<ProductPopularAnalytic> = emptyList(),
)
