package com.putrapebrianonurba.posubin.data.remote.api

import com.putrapebrianonurba.posubin.data.remote.dto.ResponseDto
import com.putrapebrianonurba.posubin.data.remote.dto.ResponseImageDto
import com.putrapebrianonurba.posubin.data.remote.dto.product.request.AddNewTileRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.product.request.UpdateTileRequestDto
import com.putrapebrianonurba.posubin.data.remote.dto.product.response.EoqDto
import com.putrapebrianonurba.posubin.data.remote.dto.product.response.TileDetailDto
import com.putrapebrianonurba.posubin.data.remote.dto.product.response.TileDto
import okhttp3.MultipartBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path

interface ProductApi {
    // IMAGES
    @Multipart
    @POST("images/upload")
    suspend fun uploadImages(
        @Part image: MultipartBody.Part
    ): ResponseImageDto

    @POST("products")
    suspend fun postProduct(
        @Body request: AddNewTileRequestDto
    ): ResponseDto

    @GET("products")
    suspend fun getTiles(): List<TileDto>

    @GET("products/{id}")
    suspend fun getTileDetail(
        @Path("id") id: Int
    ): TileDetailDto

    @PUT("products/{id}")
    suspend fun updateTile(
        @Path("id") id: Int,
        @Body request: UpdateTileRequestDto
    ): ResponseDto

    @DELETE("products/{id}")
    suspend fun deleteTile(
        @Path("id") id: Int
    ): ResponseDto

    @GET("eoq")
    suspend fun getEoqData(): EoqDto
}