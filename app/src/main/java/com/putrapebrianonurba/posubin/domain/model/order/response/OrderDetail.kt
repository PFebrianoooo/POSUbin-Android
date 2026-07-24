package com.putrapebrianonurba.posubin.domain.model.order.response

data class OrderDetail(
    val id: Int,
    val customerName: String,
    val customerPhone: String,
    val customerAddress: String,
    val paymentMethod: String,
    val paymentProofUrl: String?,
    val items: List<OrderDetailItem>,
    val status: String,
    val latestNote: String,
    val total: Double,
    val createdAt: String,
    val history: List<OrderDetailHistory>
)