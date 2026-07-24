package com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation

import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.form.SkuSheetFormState
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.form.TileFormState

data class DashboardTilesTileDetailUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val tileForm: TileFormState = TileFormState(),
    val skuSheet: SkuSheetFormState = SkuSheetFormState()
)