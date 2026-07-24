package com.putrapebrianonurba.posubin.data.remote.dto.purchase_order.response

import com.google.gson.annotations.SerializedName

data class PurchaseOrderDto(
    val id: Int,
    val status: String,
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("latest_note")
    val latestNote: String

)
