package com.putrapebrianonurba.posubin.data.remote.dto.analytics

import com.google.gson.annotations.SerializedName

data class ProductSoldAnalyticDto(
    val date: String,
    @SerializedName("items_sold")
    val itemsSold: Int
)
