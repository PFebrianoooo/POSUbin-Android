package com.putrapebrianonurba.posubin.data.remote.dto.inventory.request

import com.google.gson.annotations.SerializedName

data class UpdateSkuItemRequestDto(
    @SerializedName("sku_id")
    val skuId: Int,
    @SerializedName("qty")
    val quantity: Int
)
