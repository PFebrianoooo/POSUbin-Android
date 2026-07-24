package com.putrapebrianonurba.posubin.data.mappers

import com.putrapebrianonurba.posubin.data.remote.dto.order.request.AddOrderHistoryRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.order.request.AddOrderRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.order.response.OrderDetailDto
import com.putrapebrianonurba.posubin.data.remote.dto.order.response.OrderDetailHistoryDto
import com.putrapebrianonurba.posubin.data.remote.dto.order.response.OrderDetailItemDto
import com.putrapebrianonurba.posubin.data.remote.dto.order.response.OrderDto
import com.putrapebrianonurba.posubin.domain.model.order.request.AddOrderHistoryRequest
import com.putrapebrianonurba.posubin.domain.model.order.request.AddOrderRequest
import com.putrapebrianonurba.posubin.domain.model.order.response.Order
import com.putrapebrianonurba.posubin.domain.model.order.response.OrderDetail
import com.putrapebrianonurba.posubin.domain.model.order.response.OrderDetailHistory
import com.putrapebrianonurba.posubin.domain.model.order.response.OrderDetailItem

fun AddOrderRequest.toDto(): AddOrderRequestDto {
    return AddOrderRequestDto(
        customerName = customerName,
        customerPhone = customerPhone,
        customerAddress = customerAddress,
        paymentMethod = paymentMethod,
        paymentProofUrl = paymentProofUrl
    )
}

fun AddOrderHistoryRequest.toDto(): AddOrderHistoryRequestDto {
    return AddOrderHistoryRequestDto(
        status = status,
        note = note
    )
}

fun OrderDto.toDomain(): Order {
    return Order(
        id = id,
        customerName = customerName,
        customerPhone = customerPhone,
        customerAddress = customerAddress,
        paymentMethod = paymentMethod,
        paymentProofUrl = paymentProofUrl,
        status = status,
        total = total,
        createdAt = createdAt,
        latestNote = latestNote
    )
}

fun OrderDetailDto.toDomain(): OrderDetail {
    return OrderDetail(
        id = id,
        customerName = customerName,
        customerPhone = customerPhone,
        customerAddress = customerAddress,
        paymentMethod = paymentMethod,
        paymentProofUrl = paymentProofUrl,
        items = items.map { it.toDomain() },
        status = status,
        latestNote = latestNote,
        total = total,
        createdAt = createdAt,
        history = history.map { it.toDomain() }
    )
}

private fun OrderDetailItemDto.toDomain(): OrderDetailItem {
    return OrderDetailItem(
        id = id,
        skuId = skuId,
        productName = productName,
        skuCode = skuCode,
        qty = qty,
        price = price,
        totalPrice = totalPrice
    )
}

private fun OrderDetailHistoryDto.toDomain(): OrderDetailHistory {
    return OrderDetailHistory(
        status = status,
        note = note,
        createdAt = createdAt
    )
}