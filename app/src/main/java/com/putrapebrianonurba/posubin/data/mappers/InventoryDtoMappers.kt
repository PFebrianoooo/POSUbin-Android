package com.putrapebrianonurba.posubin.data.mappers

import com.putrapebrianonurba.posubin.data.remote.dto.inventory.request.UpdateSkuItemRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.inventory.response.StoreInventoryDto
import com.putrapebrianonurba.posubin.data.remote.dto.inventory.response.StoreInventorySkuDto
import com.putrapebrianonurba.posubin.data.remote.dto.inventory.response.WarehouseInventoryDto
import com.putrapebrianonurba.posubin.data.remote.dto.inventory.response.WarehouseInventorySkuDto
import com.putrapebrianonurba.posubin.domain.model.inventory.Request.UpdateSkuItemRequest
import com.putrapebrianonurba.posubin.domain.model.inventory.response.StoreInventory
import com.putrapebrianonurba.posubin.domain.model.inventory.response.StoreInventorySku
import com.putrapebrianonurba.posubin.domain.model.inventory.response.WarehouseInventory
import com.putrapebrianonurba.posubin.domain.model.inventory.response.WarehouseInventorySku

fun StoreInventoryDto.toDomain(): StoreInventory {
    return StoreInventory(
        id = id,
        name = name,
        highestSkuStock = highestSkuStock,
        lowestSkuStock = lowestSkuStock,
        variantCount = variantCount,
        skus = skus.map { it.toDomain() }
    )
}

private fun StoreInventorySkuDto.toDomain(): StoreInventorySku {
    return StoreInventorySku(
        skuId = skuId,
        skuCode = skuCode,
        storeStock = storeStock
    )
}

fun WarehouseInventoryDto.toDomain(): WarehouseInventory {
    return WarehouseInventory(
        id = id,
        name =  name,
        highestSkuStock = highestSkuStock,
        lowestSkuStock = lowestSkuStock,
        variantCount = variantCount,
        skus = skus.map { it.toDomain() }
    )
}

private fun WarehouseInventorySkuDto.toDomain(): WarehouseInventorySku {
    return WarehouseInventorySku(
        skuId = skuId,
        skuCode = skuCode,
        warehouseStock = warehouseStock
    )
}

fun UpdateSkuItemRequest.toDto() : UpdateSkuItemRequestDto {
    return UpdateSkuItemRequestDto (
        skuId = skuId,
        quantity = quantity
    )
}