package com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation

import com.putrapebrianonurba.posubin.domain.model.cart.request.AddToCartRequest
import com.putrapebrianonurba.posubin.domain.model.product.response.TileDetail

data class DashboardDemandDetailUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val selectedTile: TileDetail? = null,

    // CART HANDLING
    val isSelected: Boolean = false,
    val selectedProductToCart: AddToCartRequest? = null
)
