package com.putrapebrianonurba.posubin.domain.model.analytics

data class LatestTransaction(
    val id: Int,
    val customerName: String,
    val total: Int,
    val paymentMethod: String,
    val createdAt: String
)
