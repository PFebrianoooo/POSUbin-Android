package com.putrapebrianonurba.posubin.data.remote.dto.order.request

import com.google.gson.annotations.SerializedName

data class AddOrderRequestDto(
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
)
