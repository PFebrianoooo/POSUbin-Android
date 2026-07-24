package com.putrapebrianonurba.posubin.domain.model.analytics

data class ProductPopularAnalytic(
    val date: String,
    val products: List<ProductPopularItemAnalytic>
)


