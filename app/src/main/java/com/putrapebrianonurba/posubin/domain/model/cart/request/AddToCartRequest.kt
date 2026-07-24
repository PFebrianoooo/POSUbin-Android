package com.putrapebrianonurba.posubin.domain.model.cart.request

data class AddToCartRequest(
    val skuId: Int,
    val quantity: String,
)
