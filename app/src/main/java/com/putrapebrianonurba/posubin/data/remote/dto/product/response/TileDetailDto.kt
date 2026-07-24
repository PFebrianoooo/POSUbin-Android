package com.putrapebrianonurba.posubin.data.remote.dto.product.response

import com.google.gson.annotations.SerializedName

data class TileDetailDto(
    val id: Int,
    val name: String,
    @SerializedName("total_sold")
    val totalSold: Int,
    @SerializedName("price_min")
    val priceMin: Int,
    @SerializedName("price_max")
    val priceMax: Int,
    val description: String?,
    val images: List<String>?,
    val skus: List<SkuDto>
)