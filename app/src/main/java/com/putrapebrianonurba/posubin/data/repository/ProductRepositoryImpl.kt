package com.putrapebrianonurba.posubin.data.repository

import android.content.Context
import com.putrapebrianonurba.posubin.core.constants.NetworkErrors
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.core.utils.network.networkMonitorIsConnected
import com.putrapebrianonurba.posubin.data.mappers.toDomain
import com.putrapebrianonurba.posubin.data.mappers.toDto
import com.putrapebrianonurba.posubin.data.remote.api.ProductApi
import com.putrapebrianonurba.posubin.data.remote.dto.product.request.UpdateTileRequestDto
import com.putrapebrianonurba.posubin.domain.model.Response
import com.putrapebrianonurba.posubin.domain.model.ResponseImage
import com.putrapebrianonurba.posubin.domain.model.product.request.AddNewTileRequest
import com.putrapebrianonurba.posubin.domain.model.product.response.Eoq
import com.putrapebrianonurba.posubin.domain.model.product.response.Tile
import com.putrapebrianonurba.posubin.domain.model.product.response.TileDetail
import com.putrapebrianonurba.posubin.domain.repository.ProductRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okhttp3.MultipartBody
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val productApi: ProductApi
): ProductRepository {
    override suspend fun uploadProductImage(image: MultipartBody.Part): Flow<Resource<ResponseImage>> {
        return flow {
            try {
                val response = productApi.uploadImages(image)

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

    override suspend fun postTile(request: AddNewTileRequest): Flow<Resource<Response>> {
        return flow {
            try {
                val response = productApi.postProduct(request.toDto())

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

    override suspend fun getTiles(): Flow<Resource<List<Tile>>> {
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
                val response = productApi.getTiles()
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

    override suspend fun getTileDetail(id: Int): Flow<Resource<TileDetail>> {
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
                val response = productApi.getTileDetail(id)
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

    override suspend fun updateTile(id: Int, request: UpdateTileRequestDto): Flow<Resource<Response>> {
        return flow {
            try {
                val response = productApi.updateTile(id, request)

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

    override suspend fun deleteTile(id: Int): Flow<Resource<Response>> {
        return flow {
            try {
                val response = productApi.deleteTile(id)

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

    override suspend fun getEoqData(): Flow<Resource<Eoq>> {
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
                val response = productApi.getEoqData()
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
}