package com.putrapebrianonurba.posubin.domain.model.analytics

data class ProductPopularItemAnalytic(
    val productName: String,
    val items: List<ProductPopularItemSkuAnalytic>
)
