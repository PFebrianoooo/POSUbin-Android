package com.putrapebrianonurba.posubin.data.remote.dto.product.request

import com.google.gson.annotations.SerializedName

data class UpdateTileRequestDto (
    val name: String,
    val description: String,
    val skus: List<UpdateSkuItemRequestDto>,
    @SerializedName("images_to_remove")
    val imagesToRemove: List<String>,
    val images: List<String>
)