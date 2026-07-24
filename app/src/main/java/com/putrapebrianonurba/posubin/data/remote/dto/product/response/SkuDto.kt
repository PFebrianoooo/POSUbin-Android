package com.putrapebrianonurba.posubin.data.remote.dto.product.response

import com.google.gson.annotations.SerializedName

data class SkuDto(
    @SerializedName("sku_id")
    val id: Int,
    val sku: String,
    val price: Double,
    @SerializedName("store_stock")
    val storeStock: Int?,
    @SerializedName("warehouse_stock")
    val warehouseStock: Int?,
)
