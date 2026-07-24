package com.putrapebrianonurba.posubin.features.production.dash_demand.presentation

import com.putrapebrianonurba.posubin.domain.model.purchase_order.request.AddPurchaseOrderHistoryRequest
import com.putrapebrianonurba.posubin.domain.model.purchase_order.response.PurchaseOrderDetail

data class DashboardDemandDetailUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val selectedDetail: PurchaseOrderDetail? = null,

    // NEW PROGRESS ADDED
    val isSelected: Boolean = false,
    val newProgress: AddPurchaseOrderHistoryRequest? = null
)
