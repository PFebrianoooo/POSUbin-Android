package com.putrapebrianonurba.posubin.features.administration.dash_store.presentation

import com.putrapebrianonurba.posubin.domain.model.order.request.AddOrderHistoryRequest
import com.putrapebrianonurba.posubin.domain.model.order.response.OrderDetail

data class DashboardStoreOrderHistoryDetailUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val selectedDetail: OrderDetail? = null,

    // NEW PAYMENT ADDED
    val isSelected: Boolean = false,
    val newPayment: AddOrderHistoryRequest? = null

)
