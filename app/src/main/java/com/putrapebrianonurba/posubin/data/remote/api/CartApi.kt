package com.putrapebrianonurba.posubin.data.remote.api

import com.putrapebrianonurba.posubin.data.remote.dto.ResponseDto
import com.putrapebrianonurba.posubin.data.remote.dto.cart.request.AddToCartRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.cart.request.UpdateSkuItemRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.cart.response.CartDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface CartApi {
    @POST("cart")
    suspend fun addToCart(
        @Body request: AddToCartRequestDto
    ): ResponseDto

    @GET("cart")
    suspend fun getCart(): CartDto

    @PATCH("cart/increase/{sku_id}")
    suspend fun patchIncreaseSkuCartItem(
        @Path("sku_id") skuId: Int
    ): ResponseDto

    @PATCH("cart/decrease/{sku_id}")
    suspend fun patchDecreaseSkuCartItem(
        @Path("sku_id") skuId: Int
    ): ResponseDto

    @DELETE("cart/remove/{sku_id}")
    suspend fun deleteSkuCartItem(
        @Path("sku_id") skuId: Int
    ): ResponseDto

    @PATCH("cart/update")
    suspend fun updateCartItemQty(
        @Body request: UpdateSkuItemRequestDto
    ): ResponseDto
}