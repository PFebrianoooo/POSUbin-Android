package com.putrapebrianonurba.posubin.domain.repository

import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.model.Response
import com.putrapebrianonurba.posubin.domain.model.cart.request.AddToCartRequest
import com.putrapebrianonurba.posubin.domain.model.cart.response.Cart
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    suspend fun addToCart(request: AddToCartRequest): Flow<Resource<Response>>
    suspend fun getCart(): Flow<Resource<Cart>>
    suspend fun increaseSkuItem(id: Int): Flow<Resource<Response>>
    suspend fun decreaseSkuItem(id: Int): Flow<Resource<Response>>
    suspend fun deleteSkuItem(id: Int): Flow<Resource<Response>>
    suspend fun updateSkuItem(id: Int, qty: Int): Flow<Resource<Response>>
}