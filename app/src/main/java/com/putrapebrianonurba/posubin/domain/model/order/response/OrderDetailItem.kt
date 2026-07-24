package com.putrapebrianonurba.posubin.domain.model.order.response

data class OrderDetailItem(
    val id: Int,
    val skuId: Int,
    val productName: String,
    val skuCode: String,
    val price: Double,
    val qty: Int,
    val totalPrice: Double
)
