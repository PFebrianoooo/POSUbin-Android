package com.putrapebrianonurba.posubin.data.remote.dto.product.request

import com.google.gson.annotations.SerializedName


data class UpdateSkuItemRequestDto(
    @SerializedName("sku_id")
    val skuId: Int?,
    val sku: String,
    val price: Double
)
