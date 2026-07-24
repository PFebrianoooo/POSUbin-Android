package com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation

import com.putrapebrianonurba.posubin.domain.model.purchase_order.response.PurchaseOrder

data class DashboardWarehouseDemandHistoryUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val histories: List<PurchaseOrder> = emptyList(),
    val selectedHistory: PurchaseOrder? = null,
)
