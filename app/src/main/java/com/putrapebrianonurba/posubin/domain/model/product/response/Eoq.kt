package com.putrapebrianonurba.posubin.domain.model.product.response

import com.google.gson.annotations.SerializedName

data class Eoq(
    val id: Int,
    val orderingCost: String,
    val holdingCost: String,
    val updatedAt: String
)
