package com.putrapebrianonurba.posubin.data.remote.dto.inventory.response

import com.google.gson.annotations.SerializedName

data class WarehouseInventorySkuDto(
    @SerializedName("sku_id")
    val skuId: Int,
    @SerializedName("sku_code")
    val skuCode: String,
    @SerializedName("warehouse_stock")
    val warehouseStock: Int
)