package com.putrapebrianonurba.posubin.domain.model.cart.response

data class SkuCart(
    val skuId: Int,
    val product: String,
    val thumbnail: String,
    val sku: String,
    val price: Int,
    val qty: Int,
    val recommendedQty: Int
)
