package com.putrapebrianonurba.posubin.data.remote.dto.inventory.response

import com.google.gson.annotations.SerializedName

data class WarehouseInventoryDto(
    val id: Int,
    val name: String,
    @SerializedName("highest_sku_stock")
    val highestSkuStock: Int,
    @SerializedName("lowest_sku_stock")
    val lowestSkuStock: Int,
    @SerializedName("variant_count")
    val variantCount: Int,
    val skus: List<WarehouseInventorySkuDto>
)
