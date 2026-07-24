package com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation

import android.net.Uri
import com.putrapebrianonurba.posubin.domain.model.product.request.AddNewSkuRequest

data class DashboardTilesNewTileUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // NEW TILE
    val productName: String = "",
    val description: String = "",

    // LOCAL IMAGE
    val selectedLocalImages: List<Uri> = emptyList(),

    // SKU
    val onSkusSelected: Boolean = false,
    val skus: List<AddNewSkuRequest> = emptyList(),
    val newSku: String = "",
    val newPrice: String = ""

)
