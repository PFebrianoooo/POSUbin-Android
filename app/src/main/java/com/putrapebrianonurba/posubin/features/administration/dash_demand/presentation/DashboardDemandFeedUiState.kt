package com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation

import com.putrapebrianonurba.posubin.domain.model.cart.request.AddToCartRequest
import com.putrapebrianonurba.posubin.domain.model.product.response.Tile
import com.putrapebrianonurba.posubin.domain.model.product.response.TileDetail

data class DashboardDemandFeedUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA FEED
    val tiles: List<Tile> = emptyList(),

    // SELECTED ITEM FOR SHEET
    val isLoadingSelected: Boolean = false,
    val isSelected: Boolean = false,
    val selectedTile: TileDetail? = null,

    // CART HANDLING
    val selectedProductToCart: AddToCartRequest? = null
)
