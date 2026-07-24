package com.putrapebrianonurba.posubin.data.remote.dto.product.response

import com.google.gson.annotations.SerializedName

data class TileDto(
    val id: Int,
    val name: String,
    val thumbnail: String?,
    @SerializedName("price_min")
    val priceMin: Int,
    @SerializedName("price_max")
    val priceMax: Int,
    @SerializedName("variant_count")
    val variantCount: Int
)
