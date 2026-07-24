package com.putrapebrianonurba.posubin.data.remote.dto.analytics

import com.google.gson.annotations.SerializedName

data class ProductPopularItemSkuAnalyticDto(
    @SerializedName("sku_code")
    val skuCode: String,
    @SerializedName("items_sold")
    val itemsSold: Int,
)
