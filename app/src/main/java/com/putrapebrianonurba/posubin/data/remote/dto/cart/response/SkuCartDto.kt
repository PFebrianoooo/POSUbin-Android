package com.putrapebrianonurba.posubin.data.remote.dto.cart.response

import com.google.gson.annotations.SerializedName

data class SkuCartDto(
    @SerializedName("sku_id")
    val skuId: Int,
    val product: String,
    val thumbnail: String?,
    val sku: String,
    val price: Int,
    val qty: Int,
    @SerializedName("recommended_qty")
    val recommendedQty: Int
)
