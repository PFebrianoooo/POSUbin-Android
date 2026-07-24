package com.putrapebrianonurba.posubin.data.remote.dto.inventory.response

import com.google.gson.annotations.SerializedName

data class StoreInventorySkuDto(
    @SerializedName("sku_id")
    val skuId: Int,
    @SerializedName("sku_code")
    val skuCode: String,
    @SerializedName("store_stock")
    val storeStock: Int
)
