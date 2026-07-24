package com.putrapebrianonurba.posubin.data.mappers

import com.putrapebrianonurba.posubin.core.utils.common.orEmpty
import com.putrapebrianonurba.posubin.data.remote.dto.cart.request.AddToCartRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.cart.request.UpdateSkuItemRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.cart.response.CartDto
import com.putrapebrianonurba.posubin.data.remote.dto.cart.response.SkuCartDto
import com.putrapebrianonurba.posubin.domain.model.cart.request.AddToCartRequest
import com.putrapebrianonurba.posubin.domain.model.cart.request.UpdateSkuItemRequest
import com.putrapebrianonurba.posubin.domain.model.cart.response.Cart
import com.putrapebrianonurba.posubin.domain.model.cart.response.SkuCart

fun AddToCartRequest.toDto(): AddToCartRequestDto {
    return AddToCartRequestDto(
        skuId = skuId,
        quantity = quantity.toInt()
    )
}

fun CartDto.toDomain(): Cart {
    return Cart(
        cartId = cartId,
        items = items.map { it.toDomain() },
        total = total
    )
}

private fun SkuCartDto.toDomain(): SkuCart {
    return SkuCart(
        skuId = skuId,
        product = product,
        thumbnail = thumbnail.orEmpty(),
        sku = sku,
        price = price,
        qty = qty,
        recommendedQty = recommendedQty
    )
}

fun UpdateSkuItemRequest.toDto(): UpdateSkuItemRequestDto {
    return UpdateSkuItemRequestDto(
        skuId = skuId,
        quantity = quantity
    )
}