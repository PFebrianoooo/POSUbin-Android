package com.putrapebrianonurba.posubin.data.remote.dto.purchase_order.response

import com.google.gson.annotations.SerializedName

data class PurchaseOrderDetailHistoryDto(
    val status: String,
    val note: String,
    @SerializedName("created_at")
    val createdAt: String
)