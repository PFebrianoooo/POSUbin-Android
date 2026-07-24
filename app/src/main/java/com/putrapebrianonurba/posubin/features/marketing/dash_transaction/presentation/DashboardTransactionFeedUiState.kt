package com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation

import com.putrapebrianonurba.posubin.domain.model.order.response.Order

data class DashboardTransactionFeedUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val orders: List<Order> = emptyList(),
    val isPreviewVisible: Boolean = false,
    val selectedImage: String? = null
)
