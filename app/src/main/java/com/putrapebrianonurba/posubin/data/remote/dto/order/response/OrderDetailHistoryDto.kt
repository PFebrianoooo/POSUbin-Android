package com.putrapebrianonurba.posubin.data.remote.dto.order.response

import com.google.gson.annotations.SerializedName

data class OrderDetailHistoryDto(
    val status: String,
    val note: String,
    @SerializedName("created_at")
    val createdAt: String
)
