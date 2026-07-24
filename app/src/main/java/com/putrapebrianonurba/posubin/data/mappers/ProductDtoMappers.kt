package com.putrapebrianonurba.posubin.data.mappers

import com.putrapebrianonurba.posubin.core.utils.common.orEmpty
import com.putrapebrianonurba.posubin.data.remote.dto.ResponseImageDto
import com.putrapebrianonurba.posubin.data.remote.dto.product.request.AddNewSkuRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.product.request.AddNewTileRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.product.response.EoqDto
import com.putrapebrianonurba.posubin.data.remote.dto.product.response.SkuDto
import com.putrapebrianonurba.posubin.data.remote.dto.product.response.TileDetailDto
import com.putrapebrianonurba.posubin.data.remote.dto.product.response.TileDto
import com.putrapebrianonurba.posubin.domain.model.ResponseImage
import com.putrapebrianonurba.posubin.domain.model.product.request.AddNewSkuRequest
import com.putrapebrianonurba.posubin.domain.model.product.request.AddNewTileRequest
import com.putrapebrianonurba.posubin.domain.model.product.response.Eoq
import com.putrapebrianonurba.posubin.domain.model.product.response.Sku
import com.putrapebrianonurba.posubin.domain.model.product.response.Tile
import com.putrapebrianonurba.posubin.domain.model.product.response.TileDetail

fun TileDto.toDomain(): Tile {
    return Tile (
        id = id,
        name = name,
        thumbnail = thumbnail.orEmpty(),
        priceMin = priceMin,
        priceMax = priceMax,
        variantCount = variantCount
    )
}

fun AddNewTileRequest.toDto(): AddNewTileRequestDto {
    return AddNewTileRequestDto(
        name = name,
        description = description,
        images = images,
        skus = skus.map { it.toDto() }
    )
}

fun ResponseImageDto.toDomain(): ResponseImage {
    return ResponseImage(
        message = message,
        imageUrl = imageUrl
    )
}

private fun AddNewSkuRequest.toDto(): AddNewSkuRequestDto {
    return AddNewSkuRequestDto(
        sku = sku,
        price = price
    )
}

fun TileDetailDto.toDomain(): TileDetail {
    return TileDetail(
        id = id,
        name = name,
        totalSold = totalSold,
        priceMin = priceMin,
        priceMax = priceMax,
        description = description.orEmpty(),
        images = images.orEmpty(),
        skus = skus.map { it.toDomain() }
    )
}

fun SkuDto.toDomain(): Sku {
    return Sku(
        id = id,
        sku = sku,
        price = price,
        storeStock = storeStock.orEmpty(),
        warehouseStock = warehouseStock.orEmpty()
    )
}

fun EoqDto.toDomain(): Eoq {
    return Eoq(
        id = id,
        orderingCost = orderingCost,
        holdingCost = holdingCost,
        updatedAt = updatedAt
    )
}
