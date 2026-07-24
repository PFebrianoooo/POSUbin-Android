package com.putrapebrianonurba.posubin.domain.repository

import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.model.Response
import com.putrapebrianonurba.posubin.domain.model.inventory.response.StoreInventory
import com.putrapebrianonurba.posubin.domain.model.inventory.response.WarehouseInventory
import kotlinx.coroutines.flow.Flow

interface InventoryRepository {
    suspend fun getStoreInventory(): Flow<Resource<List<StoreInventory>>>
    suspend fun getWarehouseInventory(): Flow<Resource<List<WarehouseInventory>>>
    suspend fun increaseSkuInventoryItem(id: Int): Flow<Resource<Response>>
    suspend fun decreaseSkuInventoryItem(id: Int): Flow<Resource<Response>>
    suspend fun updateSkuInventoryItem(id: Int, qty: Int): Flow<Resource<Response>>
}