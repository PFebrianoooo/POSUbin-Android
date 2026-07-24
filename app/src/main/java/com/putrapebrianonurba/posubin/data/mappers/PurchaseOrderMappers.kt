package com.putrapebrianonurba.posubin.data.mappers

import com.putrapebrianonurba.posubin.data.remote.dto.purchase_order.request.AddPurchaseOrderHistoryRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.purchase_order.response.PurchaseOrderDetailDto
import com.putrapebrianonurba.posubin.data.remote.dto.purchase_order.response.PurchaseOrderDetailHistoryDto
import com.putrapebrianonurba.posubin.data.remote.dto.purchase_order.response.PurchaseOrderDetailItemsDto
import com.putrapebrianonurba.posubin.data.remote.dto.purchase_order.response.PurchaseOrderDto
import com.putrapebrianonurba.posubin.domain.model.purchase_order.request.AddPurchaseOrderHistoryRequest
import com.putrapebrianonurba.posubin.domain.model.purchase_order.response.PurchaseOrder
import com.putrapebrianonurba.posubin.domain.model.purchase_order.response.PurchaseOrderDetail
import com.putrapebrianonurba.posubin.domain.model.purchase_order.response.PurchaseOrderDetailHistory
import com.putrapebrianonurba.posubin.domain.model.purchase_order.response.PurchaseOrderDetailItems

fun PurchaseOrderDto.toDomain(): PurchaseOrder {
    return PurchaseOrder(
        id = id,
        status = status,
        createdAt = createdAt,
        latestNote = latestNote
    )
}

fun PurchaseOrderDetailDto.toDomain(): PurchaseOrderDetail {
    return PurchaseOrderDetail(
        id = id,
        status = status,
        createdAt = createdAt,
        latestNote = latestNote,
        totalQty = totalQty,
        items = items.map { it.toDomain() },
        history = history.map { it.toDomain() }
    )
}

private fun PurchaseOrderDetailItemsDto.toDomain(): PurchaseOrderDetailItems {
    return PurchaseOrderDetailItems(
        id = id,
        skuId = skuId,
        productName = productName,
        skuCode = skuCode,
        qty = qty
    )
}

private fun PurchaseOrderDetailHistoryDto.toDomain(): PurchaseOrderDetailHistory {
    return PurchaseOrderDetailHistory(
        status = status,
        note = note,
        createdAt = createdAt
    )
}

fun AddPurchaseOrderHistoryRequest.toDto(): AddPurchaseOrderHistoryRequestDto {
    return AddPurchaseOrderHistoryRequestDto(
        status = status,
        note = note
    )
}