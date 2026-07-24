package com.putrapebrianonurba.posubin.domain.model.purchase_order.response

data class PurchaseOrderDetailItems(
    val id: Int,
    val skuId: Int,
    val productName: String,
    val skuCode: String,
    val qty: Int
)
