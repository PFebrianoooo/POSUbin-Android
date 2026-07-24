package com.putrapebrianonurba.posubin.features.administration.dash_store.presentation

import com.putrapebrianonurba.posubin.domain.model.order.response.Order

data class DashboardStoreOrderHistoryUiState (
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val orders: List<Order> = emptyList(),
    val isPreviewVisible: Boolean = false,
    val selectedImage: String? = null
)