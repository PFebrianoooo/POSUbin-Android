package com.putrapebrianonurba.posubin.data.repository

import android.content.Context
import com.putrapebrianonurba.posubin.core.constants.NetworkErrors
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.core.utils.network.networkMonitorIsConnected
import com.putrapebrianonurba.posubin.data.mappers.toDomain
import com.putrapebrianonurba.posubin.data.mappers.toDto
import com.putrapebrianonurba.posubin.data.remote.api.InventoryApi
import com.putrapebrianonurba.posubin.domain.model.Response
import com.putrapebrianonurba.posubin.domain.model.inventory.Request.UpdateSkuItemRequest
import com.putrapebrianonurba.posubin.domain.model.inventory.response.StoreInventory
import com.putrapebrianonurba.posubin.domain.model.inventory.response.WarehouseInventory
import com.putrapebrianonurba.posubin.domain.repository.InventoryRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class InventoryRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val inventoryApi: InventoryApi
): InventoryRepository {
    override suspend fun getStoreInventory(): Flow<Resource<List<StoreInventory>>> {
        return flow {
            // LOADING
            emit(Resource.Loading(true))

            // CHECK CONNECTION AVAILABILITY
            if (!networkMonitorIsConnected(context)) {
                emit(Resource.NoInternet(true))
                emit(Resource.Loading(false))
                emit(Resource.Error(NetworkErrors.NO_INTERNET.message))
                return@flow
            }

            // DISABLE NETWORK CONNECTION TIMEOUT
            emit(Resource.NoInternet(false))

            // REQUEST INVENTORY API
            try {
                val response = inventoryApi.getStoreInventory()
                emit(
                    Resource.Success(
                        data = response.map { it.toDomain() }
                    )
                )

            } catch (_: IOException) {
                emit(Resource.Error(NetworkErrors.UNSTABLE_CONNECTION.message))
            } catch (_: HttpException) {
                emit(Resource.Error(NetworkErrors.HTTP_ERROR.message))
            } catch (_: Exception) {
                emit(Resource.Error(NetworkErrors.UNKNOWN.message))
            } finally {
                emit(Resource.Loading(false))
            }
        }
    }

    override suspend fun getWarehouseInventory(): Flow<Resource<List<WarehouseInventory>>> {
        return flow {
            // LOADING
            emit(Resource.Loading(true))

            // CHECK CONNECTION AVAILABILITY
            if (!networkMonitorIsConnected(context)) {
                emit(Resource.NoInternet(true))
                emit(Resource.Loading(false))
                emit(Resource.Error(NetworkErrors.NO_INTERNET.message))
                return@flow
            }

            // DISABLE NETWORK CONNECTION TIMEOUT
            emit(Resource.NoInternet(false))

            // REQUEST INVENTORY API
            try {
                val response = inventoryApi.getWarehouseInventory()
                emit(
                    Resource.Success(
                        data = response.map { it.toDomain() }
                    )
                )

            } catch (_: IOException) {
                emit(Resource.Error(NetworkErrors.UNSTABLE_CONNECTION.message))
            } catch (_: HttpException) {
                emit(Resource.Error(NetworkErrors.HTTP_ERROR.message))
            } catch (_: Exception) {
                emit(Resource.Error(NetworkErrors.UNKNOWN.message))
            } finally {
                emit(Resource.Loading(false))
            }
        }
    }

    override suspend fun increaseSkuInventoryItem(id: Int): Flow<Resource<Response>> {
        return flow {
            try {
                val response = inventoryApi.patchIncreaseSkuInventoryItem(id)
                emit(Resource.Success(data = response.toDomain()))

            } catch (_: IOException) {
                emit(Resource.Error(NetworkErrors.UNSTABLE_CONNECTION.message))
            } catch (_: HttpException) {
                emit(Resource.Error(NetworkErrors.HTTP_ERROR.message))
            } catch (_: Exception) {
                emit(Resource.Error(NetworkErrors.UNKNOWN.message))
            }
        }
    }

    override suspend fun decreaseSkuInventoryItem(id: Int): Flow<Resource<Response>> {
        return flow {
            try {
                val response = inventoryApi.patchDecreaseSkuInventoryItem(id)
                emit(Resource.Success(data = response.toDomain()))

            } catch (_: IOException) {
                emit(Resource.Error(NetworkErrors.UNSTABLE_CONNECTION.message))
            } catch (_: HttpException) {
                emit(Resource.Error(NetworkErrors.HTTP_ERROR.message))
            } catch (_: Exception) {
                emit(Resource.Error(NetworkErrors.UNKNOWN.message))
            }
        }
    }

    override suspend fun updateSkuInventoryItem(id: Int, qty: Int): Flow<Resource<Response>> {
        return flow {
            try {
                val response = inventoryApi.updateSkuInventoryItem(
                    UpdateSkuItemRequest(
                        skuId = id,
                        quantity = qty
                    ).toDto()
                )
                emit(Resource.Success(data = response.toDomain()))
            } catch (_: IOException) {
                emit(Resource.Error(NetworkErrors.UNSTABLE_CONNECTION.message))
            } catch (_: HttpException) {
                emit(Resource.Error(NetworkErrors.HTTP_ERROR.message))
            } catch (_: Exception) {
                emit(Resource.Error(NetworkErrors.UNKNOWN.message))
            }
        }
    }
}