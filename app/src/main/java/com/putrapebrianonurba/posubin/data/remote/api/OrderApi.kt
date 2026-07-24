package com.putrapebrianonurba.posubin.data.remote.api

import com.putrapebrianonurba.posubin.data.remote.dto.ResponseDto
import com.putrapebrianonurba.posubin.data.remote.dto.ResponseImageDto
import com.putrapebrianonurba.posubin.data.remote.dto.order.request.AddOrderHistoryRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.order.request.AddOrderRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.order.response.OrderDetailDto
import com.putrapebrianonurba.posubin.data.remote.dto.order.response.OrderDto
import okhttp3.MultipartBody
import okhttp3.ResponseBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path

interface OrderApi {
    // IMAGE
    @Multipart
    @POST("images/upload")
    suspend fun uploadImages(
        @Part image: MultipartBody.Part
    ): ResponseImageDto

    @POST("orders/1")
    suspend fun postOrder(
        @Body request: AddOrderRequestDto
    ): ResponseDto

    @GET("orders")
    suspend fun getOrders(): List<OrderDto>

    @GET("orders/{id}")
    suspend fun getOrderDetail(
        @Path("id") id: Int
    ): OrderDetailDto

    @PATCH("orders/{id}/status/")
    suspend fun patchOrderHistory(
        @Path("id") id: Int,
        @Body request: AddOrderHistoryRequestDto
    ): ResponseDto

    @GET("orders/{id}/download")
    suspend fun downloadOrder(
        @Path("id") id: Int
    ): ResponseBody
}