package com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation

import com.putrapebrianonurba.posubin.domain.model.analytics.ProductPopularAnalytic
import com.putrapebrianonurba.posubin.domain.model.analytics.ProductSoldAnalytic
import com.putrapebrianonurba.posubin.domain.model.analytics.RevenueAnalytic

data class DashboardCashierAnalyticsUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val revenue: List<RevenueAnalytic> = emptyList(),
    val productSold: List<ProductSoldAnalytic> = emptyList(),
    val productPopular: List<ProductPopularAnalytic> = emptyList(),
)
