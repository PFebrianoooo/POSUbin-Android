package com.putrapebrianonurba.posubin.domain.model.product.response

data class TileDetail(
    val id: Int,
    val name: String,
    val totalSold: Int,
    val priceMin: Int,
    val priceMax: Int,
    val description: String,
    val images: List<String>,
    val skus: List<Sku>
)
