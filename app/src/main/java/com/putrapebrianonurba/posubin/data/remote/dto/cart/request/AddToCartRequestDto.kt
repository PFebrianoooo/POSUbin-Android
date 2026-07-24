package com.putrapebrianonurba.posubin.data.remote.dto.cart.request

import com.google.gson.annotations.SerializedName

data class AddToCartRequestDto(
    @SerializedName("sku_id")
    val skuId: Int,
    val quantity: Int
)
