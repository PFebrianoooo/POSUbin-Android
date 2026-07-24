package com.putrapebrianonurba.posubin.data.repository

import android.content.Context
import android.os.Environment
import com.putrapebrianonurba.posubin.core.constants.NetworkErrors
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.core.utils.network.networkMonitorIsConnected
import com.putrapebrianonurba.posubin.data.mappers.toDomain
import com.putrapebrianonurba.posubin.data.mappers.toDto
import com.putrapebrianonurba.posubin.data.remote.api.PurchaseOrdersApi
import com.putrapebrianonurba.posubin.domain.model.Response
import com.putrapebrianonurba.posubin.domain.model.purchase_order.request.AddPurchaseOrderHistoryRequest
import com.putrapebrianonurba.posubin.domain.model.purchase_order.response.PurchaseOrder
import com.putrapebrianonurba.posubin.domain.model.purchase_order.response.PurchaseOrderDetail
import com.putrapebrianonurba.posubin.domain.repository.PurchaseOrderRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import javax.inject.Inject

class PurchaseOrderRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val purchaseOrdersApi: PurchaseOrdersApi,
): PurchaseOrderRepository {
    override suspend fun createPurchaseOrder(): Flow<Resource<Response>> {
        return flow {
            try {
                val response = purchaseOrdersApi.postPurchaseOrder()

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

    override suspend fun getPurchaseOrders(): Flow<Resource<List<PurchaseOrder>>> {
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
                val response = purchaseOrdersApi.getPurchaseOrders()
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

    override suspend fun getPurchaseOrderDetail(id: Int): Flow<Resource<PurchaseOrderDetail>> {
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
                val response = purchaseOrdersApi.getPurchaseOrderDetail(id)
                emit(Resource.Success(data = response.toDomain()))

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

    override suspend fun patchPurchaseOrderHistory(id: Int, request: AddPurchaseOrderHistoryRequest): Flow<Resource<Response>> {
        return flow {
            try {
                val response = purchaseOrdersApi.patchPurchaseOrderHistory(id, request.toDto())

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

    override suspend fun downloadPurchaseOrderReceipt(id: Int, context: Context): Flow<Resource<File>> {
        return flow {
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


            try {
                val responseBody = purchaseOrdersApi.downloadPurchaseOrder(id)
                val downloadDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                val targetFile = File(downloadDir, "Surat_Permintaan_Restock_$id.pdf")

                withContext(Dispatchers.IO) {
                    responseBody.byteStream().use { inputStream ->
                        FileOutputStream(targetFile).use { outputStream ->
                            inputStream.copyTo(outputStream)
                        }
                    }
                }
                emit(Resource.Success(data = targetFile))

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
}