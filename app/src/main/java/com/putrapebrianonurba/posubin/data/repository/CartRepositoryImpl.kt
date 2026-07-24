package com.putrapebrianonurba.posubin.data.repository

import android.content.Context
import com.putrapebrianonurba.posubin.core.constants.NetworkErrors
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.core.utils.network.networkMonitorIsConnected
import com.putrapebrianonurba.posubin.data.mappers.toDomain
import com.putrapebrianonurba.posubin.data.mappers.toDto
import com.putrapebrianonurba.posubin.data.remote.api.CartApi
import com.putrapebrianonurba.posubin.domain.model.Response
import com.putrapebrianonurba.posubin.domain.model.cart.request.AddToCartRequest
import com.putrapebrianonurba.posubin.domain.model.cart.request.UpdateSkuItemRequest
import com.putrapebrianonurba.posubin.domain.model.cart.response.Cart
import com.putrapebrianonurba.posubin.domain.repository.CartRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject


class CartRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val cartApi: CartApi
): CartRepository{
    override suspend fun addToCart(request: AddToCartRequest): Flow<Resource<Response>> {
        return flow {
            try {
                val response = cartApi.addToCart(request.toDto())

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

    override suspend fun getCart(): Flow<Resource<Cart>> {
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
                val response = cartApi.getCart()
                emit(
                    Resource.Success(
                        data = response.toDomain()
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

    override suspend fun increaseSkuItem(id: Int): Flow<Resource<Response>> {
        return flow {
            try {
                val response = cartApi.patchIncreaseSkuCartItem(id)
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

    override suspend fun decreaseSkuItem(id: Int): Flow<Resource<Response>> {
        return flow {
            try {
                val response = cartApi.patchDecreaseSkuCartItem(id)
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

    override suspend fun deleteSkuItem(id: Int): Flow<Resource<Response>> {
        return flow {
            try {
                val response = cartApi.deleteSkuCartItem(id)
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

    override suspend fun updateSkuItem(id: Int, qty: Int): Flow<Resource<Response>> {
        return flow {
            try {
                val response = cartApi.updateCartItemQty(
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