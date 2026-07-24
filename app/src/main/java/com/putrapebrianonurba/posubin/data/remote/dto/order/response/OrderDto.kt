package com.putrapebrianonurba.posubin.data.remote.dto.order.response

import com.google.gson.annotations.SerializedName

data class OrderDto(
    val id: Int,
    @SerializedName("customer_name")
    val customerName: String,
    @SerializedName("customer_phone")
    val customerPhone: String,
    @SerializedName("customer_address")
    val customerAddress: String,
    @SerializedName("payment_method")
    val paymentMethod: String,
    @SerializedName("payment_proof_url")
    val paymentProofUrl: String?,
    val status: String,
    val total: Double,
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("latest_note")
    val latestNote: String
)

