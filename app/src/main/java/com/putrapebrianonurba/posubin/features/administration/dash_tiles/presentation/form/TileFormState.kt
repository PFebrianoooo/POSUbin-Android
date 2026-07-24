package com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.form

import android.net.Uri
import com.putrapebrianonurba.posubin.domain.model.product.response.Sku

data class TileFormState(
    val name: String = "",
    val description: String = "",
    val images: List<String> = emptyList(),
    val skus: List<Sku> = emptyList(),
    val selectedLocalImages: List<Uri> = emptyList()
)
