package com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation

import com.putrapebrianonurba.posubin.domain.model.purchase_order.response.PurchaseOrder

data class DashboardReceptionFeedUiState (
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val histories: List<PurchaseOrder> = emptyList(),
)