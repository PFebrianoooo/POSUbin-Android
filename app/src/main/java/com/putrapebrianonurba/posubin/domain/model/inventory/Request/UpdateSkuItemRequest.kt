package com.putrapebrianonurba.posubin.domain.model.inventory.Request

import com.google.gson.annotations.SerializedName

data class UpdateSkuItemRequest(
    @SerializedName("sku_id")
    val skuId: Int,
    @SerializedName("qty")
    val quantity: Int
)
