package com.putrapebrianonurba.posubin.data.remote.dto.product.response

import com.google.gson.annotations.SerializedName

data class EoqDto(
    val id: Int,
    @SerializedName("ordering_cost")
    val orderingCost: String,
    @SerializedName("holding_cost")
    val holdingCost: String,
    @SerializedName("updated_at")
    val updatedAt: String
)