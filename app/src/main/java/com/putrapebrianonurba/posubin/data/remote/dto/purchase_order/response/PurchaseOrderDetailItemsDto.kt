package com.putrapebrianonurba.posubin.data.remote.dto.purchase_order.response

import com.google.gson.annotations.SerializedName

data class PurchaseOrderDetailItemsDto(
    val id: Int,
    @SerializedName("sku_id")
    val skuId: Int,
    @SerializedName("product_name")
    val productName: String,
    @SerializedName("sku_code")
    val skuCode: String,
    val qty: Int
)
