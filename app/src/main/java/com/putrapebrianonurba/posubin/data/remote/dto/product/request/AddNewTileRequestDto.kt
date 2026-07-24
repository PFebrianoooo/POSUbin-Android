package com.putrapebrianonurba.posubin.data.remote.dto.product.request

data class AddNewTileRequestDto(
    val name: String,
    val description: String,
    val images: List<String>,
    val skus: List<AddNewSkuRequestDto>
)