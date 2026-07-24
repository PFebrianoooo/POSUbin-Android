package com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation

import com.putrapebrianonurba.posubin.domain.model.cart.response.Cart

data class DashboardDemandCartUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA CART
    val cart: Cart? = null,

    // SKU
    val skuQtyField: Map<Int, String> = emptyMap(),
)
