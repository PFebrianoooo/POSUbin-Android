package com.putrapebrianonurba.posubin.data.remote.dto.order.response

import com.google.gson.annotations.SerializedName

data class OrderDetailItemDto(
    val id: Int,
    @SerializedName("sku_id")
    val skuId: Int,
    @SerializedName("product_name")
    val productName: String,
    @SerializedName("sku_code")
    val skuCode: String,
    @SerializedName("unit_price")
    val price: Double,
    val qty: Int,
    @SerializedName("item_total_price")
    val totalPrice: Double
)
