package com.putrapebrianonurba.posubin.domain.model.product.request

data class AddNewTileRequest(
    val name: String,
    val description: String,
    val images: List<String>,
    val skus: List<AddNewSkuRequest>
)