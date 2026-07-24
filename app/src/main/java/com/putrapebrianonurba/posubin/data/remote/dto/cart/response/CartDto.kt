package com.putrapebrianonurba.posubin.data.remote.dto.cart.response

import com.google.gson.annotations.SerializedName

data class CartDto(
    @SerializedName("cart_id")
    val cartId: Int,
    val items: List<SkuCartDto>,
    val total: Int
)
