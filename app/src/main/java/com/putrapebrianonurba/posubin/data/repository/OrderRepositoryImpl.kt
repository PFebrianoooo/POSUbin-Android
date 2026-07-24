package com.putrapebrianonurba.posubin.data.repository

import android.content.Context
import android.os.Environment
import com.putrapebrianonurba.posubin.core.constants.NetworkErrors
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.core.utils.network.networkMonitorIsConnected
import com.putrapebrianonurba.posubin.data.mappers.toDomain
import com.putrapebrianonurba.posubin.data.mappers.toDto
import com.putrapebrianonurba.posubin.data.remote.api.OrderApi
import com.putrapebrianonurba.posubin.domain.model.Response
import com.putrapebrianonurba.posubin.domain.model.ResponseImage
import com.putrapebrianonurba.posubin.domain.model.order.request.AddOrderHistoryRequest
import com.putrapebrianonurba.posubin.domain.model.order.request.AddOrderRequest
import com.putrapebrianonurba.posubin.domain.model.order.response.Order
import com.putrapebrianonurba.posubin.domain.model.order.response.OrderDetail
import com.putrapebrianonurba.posubin.domain.repository.OrderRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import okhttp3.MultipartBody
import retrofit2.HttpException
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import javax.inject.Inject

class OrderRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val orderApi: OrderApi
): OrderRepository {
    override suspend fun uploadPaymentProofImage(images: MultipartBody.Part): Flow<Resource<ResponseImage>> {
        return flow {
            try {
                val response = orderApi.uploadImages(images)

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

    override suspend fun postOrder(request: AddOrderRequest): Flow<Resource<Response>> {
        return flow {
            try {
                val response = orderApi.postOrder(request.toDto())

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

    override suspend fun getOrders(): Flow<Resource<List<Order>>> {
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
                val response = orderApi.getOrders()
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

    override suspend fun getOrderDetail(id: Int): Flow<Resource<OrderDetail>> {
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
                val response = orderApi.getOrderDetail(id)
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

    override suspend fun patchPaymentHistory(id: Int, request: AddOrderHistoryRequest): Flow<Resource<Response>> {
        return flow {
            try {
                val response = orderApi.patchOrderHistory(id, request.toDto())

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

    override suspend fun downloadOrderReceipt(id: Int, context: Context): Flow<Resource<File>> {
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
                val responseBody = orderApi.downloadOrder(id)
                val downloadDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                val targetFile = File(downloadDir, "E-Receipt_Order_$id.pdf")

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