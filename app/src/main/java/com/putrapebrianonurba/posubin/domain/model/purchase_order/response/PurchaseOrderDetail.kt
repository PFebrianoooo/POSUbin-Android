package com.putrapebrianonurba.posubin.domain.model.purchase_order.response

data class PurchaseOrderDetail(
    val id: Int,
    val status: String,
    val createdAt: String,
    val latestNote: String,
    val totalQty: Int,
    val items: List<PurchaseOrderDetailItems>,
    val history: List<PurchaseOrderDetailHistory>
)
