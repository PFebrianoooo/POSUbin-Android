package com.putrapebrianonurba.posubin.domain.repository

import android.content.Context
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.model.Response
import com.putrapebrianonurba.posubin.domain.model.purchase_order.request.AddPurchaseOrderHistoryRequest
import com.putrapebrianonurba.posubin.domain.model.purchase_order.response.PurchaseOrder
import com.putrapebrianonurba.posubin.domain.model.purchase_order.response.PurchaseOrderDetail
import kotlinx.coroutines.flow.Flow
import java.io.File

interface PurchaseOrderRepository {
    suspend fun createPurchaseOrder(): Flow<Resource<Response>>
    suspend fun getPurchaseOrders(): Flow<Resource<List<PurchaseOrder>>>
    suspend fun getPurchaseOrderDetail(id: Int): Flow<Resource<PurchaseOrderDetail>>
    suspend fun patchPurchaseOrderHistory(id: Int, request: AddPurchaseOrderHistoryRequest): Flow<Resource<Response>>
    suspend fun downloadPurchaseOrderReceipt(id: Int, context: Context): Flow<Resource<File>>
}