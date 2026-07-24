package com.putrapebrianonurba.posubin.domain.model.order.response

data class Order(
    val id: Int,
    val customerName: String,
    val customerPhone: String,
    val customerAddress: String,
    val paymentMethod: String,
    val paymentProofUrl: String?,
    val status: String,
    val total: Double,
    val createdAt: String,
    val latestNote: String
)
