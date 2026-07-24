package com.putrapebrianonurba.posubin.domain.model.order.request

data class AddOrderRequest(
    val customerName: String,
    val customerPhone: String,
    val customerAddress: String,
    val paymentMethod: String,
    val paymentProofUrl: String?,
)
