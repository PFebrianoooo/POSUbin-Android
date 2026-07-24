package com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation

import com.putrapebrianonurba.posubin.domain.model.product.response.Tile

data class DashboardTilesFeedUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    val tiles: List<Tile> = emptyList()
)
