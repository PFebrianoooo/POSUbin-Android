package com.putrapebrianonurba.posubin.features.production.dash_demand.presentation

import com.putrapebrianonurba.posubin.domain.model.purchase_order.response.PurchaseOrder

data class DashboardDemandFeedUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val histories: List<PurchaseOrder> = emptyList(),
)
