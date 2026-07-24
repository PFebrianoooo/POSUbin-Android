package com.putrapebrianonurba.posubin.data.remote.api

import com.putrapebrianonurba.posubin.data.remote.dto.ResponseDto
import com.putrapebrianonurba.posubin.data.remote.dto.inventory.request.UpdateSkuItemRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.inventory.response.StoreInventoryDto
import com.putrapebrianonurba.posubin.data.remote.dto.inventory.response.WarehouseInventoryDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.Path

interface InventoryApi {
    @GET("store")
    suspend fun getStoreInventory(): List<StoreInventoryDto>

    @GET("warehouse")
    suspend fun getWarehouseInventory(): List<WarehouseInventoryDto>

    @PATCH("warehouse/increase/{sku_id}")
    suspend fun patchIncreaseSkuInventoryItem(
        @Path("sku_id") skuId: Int
    ): ResponseDto

    @PATCH("warehouse/decrease/{sku_id}")
    suspend fun patchDecreaseSkuInventoryItem(
        @Path("sku_id") skuId: Int
    ): ResponseDto


    @PATCH("warehouse/update")
    suspend fun updateSkuInventoryItem(
        @Body request: UpdateSkuItemRequestDto
    ): ResponseDto
}