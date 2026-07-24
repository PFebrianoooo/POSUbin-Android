package com.putrapebrianonurba.posubin.domain.repository

import android.content.Context
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.model.Response
import com.putrapebrianonurba.posubin.domain.model.ResponseImage
import com.putrapebrianonurba.posubin.domain.model.order.request.AddOrderHistoryRequest
import com.putrapebrianonurba.posubin.domain.model.order.request.AddOrderRequest
import com.putrapebrianonurba.posubin.domain.model.order.response.Order
import com.putrapebrianonurba.posubin.domain.model.order.response.OrderDetail
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody
import java.io.File

interface OrderRepository {
    suspend fun uploadPaymentProofImage(images: MultipartBody.Part): Flow<Resource<ResponseImage>>
    suspend fun postOrder(request: AddOrderRequest): Flow<Resource<Response>>
    suspend fun getOrders(): Flow<Resource<List<Order>>>
    suspend fun getOrderDetail(id: Int): Flow<Resource<OrderDetail>>
    suspend fun patchPaymentHistory(id: Int, request: AddOrderHistoryRequest): Flow<Resource<Response>>
    suspend fun downloadOrderReceipt(id: Int, context: Context): Flow<Resource<File>>
}