package com.putrapebrianonurba.posubin.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ResponseImageDto(
    val message: String,
    @SerializedName("image_url")
    val imageUrl: String
)
