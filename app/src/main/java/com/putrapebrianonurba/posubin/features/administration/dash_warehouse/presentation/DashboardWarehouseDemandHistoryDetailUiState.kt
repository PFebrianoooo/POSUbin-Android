package com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation

import com.putrapebrianonurba.posubin.domain.model.purchase_order.response.PurchaseOrderDetail

data class DashboardWarehouseDemandHistoryDetailUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val selectedDetail: PurchaseOrderDetail? = null,
)
