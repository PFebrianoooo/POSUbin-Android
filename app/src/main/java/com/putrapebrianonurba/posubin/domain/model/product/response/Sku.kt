package com.putrapebrianonurba.posubin.domain.model.product.response

data class Sku(
    val id: Int,
    val sku: String,
    val price: Double,
    val storeStock: Int? = null,
    val warehouseStock: Int? = null,
)
