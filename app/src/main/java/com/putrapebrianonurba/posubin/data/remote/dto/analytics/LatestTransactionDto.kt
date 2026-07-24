package com.putrapebrianonurba.posubin.data.remote.dto.analytics

import com.google.gson.annotations.SerializedName

data class LatestTransactionDto(
    val id: Int,
    @SerializedName("customer_name")
    val customerName: String,
    val total: Int,
    @SerializedName("payment_method")
    val paymentMethod: String,
    @SerializedName("created_at")
    val createdAt: String
)
