package com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.form

import com.putrapebrianonurba.posubin.domain.model.product.response.Sku

data class SkuSheetFormState(
    val isOpen: Boolean = false,
    val selectedSku: Sku? = null,
    val skuCode: String = "",
    val price: String = ""
)
