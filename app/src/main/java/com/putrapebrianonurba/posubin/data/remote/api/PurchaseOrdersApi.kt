package com.putrapebrianonurba.posubin.data.remote.api

import com.putrapebrianonurba.posubin.data.remote.dto.ResponseDto
import com.putrapebrianonurba.posubin.data.remote.dto.purchase_order.request.AddPurchaseOrderHistoryRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.purchase_order.response.PurchaseOrderDetailDto
import com.putrapebrianonurba.posubin.data.remote.dto.purchase_order.response.PurchaseOrderDto
import okhttp3.ResponseBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface PurchaseOrdersApi {
    @POST("purchase-orders/2")
    suspend fun postPurchaseOrder(): ResponseDto

    @GET("purchase-orders")
    suspend fun getPurchaseOrders(): List<PurchaseOrderDto>

    @GET("purchase-orders/{id}")
    suspend fun getPurchaseOrderDetail(
        @Path("id") id: Int
    ): PurchaseOrderDetailDto

    @PATCH("purchase-orders/{id}/status")
    suspend fun patchPurchaseOrderHistory(
        @Path("id") id: Int,
        @Body request: AddPurchaseOrderHistoryRequestDto
    ): ResponseDto

    @GET("purchase-orders/{id}/download")
    suspend fun downloadPurchaseOrder(
        @Path("id") id: Int
    ): ResponseBody
}