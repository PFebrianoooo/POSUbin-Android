package com.putrapebrianonurba.posubin.data.remote.dto.analytics

import com.google.gson.annotations.SerializedName

data class ProductPopularItemAnalyticDto(
    @SerializedName("product_name")
    val productName: String,
    val items: List<ProductPopularItemSkuAnalyticDto>
)
