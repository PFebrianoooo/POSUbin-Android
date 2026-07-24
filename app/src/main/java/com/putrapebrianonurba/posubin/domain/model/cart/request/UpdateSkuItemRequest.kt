package com.putrapebrianonurba.posubin.domain.model.cart.request

data class UpdateSkuItemRequest(
    val skuId: Int,
    val quantity: Int
)
