package com.putrapebrianonurba.posubin.domain.model.inventory.response

data class StoreInventory(
    val id: Int,
    val name: String,
    val highestSkuStock: Int,
    val lowestSkuStock: Int,
    val variantCount: Int,
    val skus: List<StoreInventorySku>
)
