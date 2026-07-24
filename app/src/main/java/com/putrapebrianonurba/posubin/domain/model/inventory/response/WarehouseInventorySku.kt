package com.putrapebrianonurba.posubin.domain.model.inventory.response

data class WarehouseInventorySku(
    val skuId: Int,
    val skuCode: String,
    val warehouseStock: Int
)
