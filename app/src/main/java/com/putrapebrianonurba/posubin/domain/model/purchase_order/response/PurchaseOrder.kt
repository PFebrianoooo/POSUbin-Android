package com.putrapebrianonurba.posubin.domain.model.purchase_order.response

data class PurchaseOrder(
    val id: Int,
    val status: String,
    val createdAt: String,
    val latestNote: String
)
