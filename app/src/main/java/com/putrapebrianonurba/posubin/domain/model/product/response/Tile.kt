package com.putrapebrianonurba.posubin.domain.model.product.response

data class Tile(
    val id: Int,
    val name: String,
    val thumbnail: String,
    val priceMin: Int,
    val priceMax: Int,
    val variantCount: Int
)
