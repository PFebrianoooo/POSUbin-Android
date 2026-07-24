package com.putrapebrianonurba.posubin.domain.repository

import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.data.remote.dto.product.request.UpdateTileRequestDto
import com.putrapebrianonurba.posubin.domain.model.Response
import com.putrapebrianonurba.posubin.domain.model.ResponseImage
import com.putrapebrianonurba.posubin.domain.model.product.request.AddNewTileRequest
import com.putrapebrianonurba.posubin.domain.model.product.response.Eoq
import com.putrapebrianonurba.posubin.domain.model.product.response.Tile
import com.putrapebrianonurba.posubin.domain.model.product.response.TileDetail
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody

interface ProductRepository {
    suspend fun uploadProductImage(image: MultipartBody.Part): Flow<Resource<ResponseImage>>
    suspend fun postTile(request: AddNewTileRequest): Flow<Resource<Response>>
    suspend fun getTiles(): Flow<Resource<List<Tile>>>
    suspend fun getTileDetail(id: Int): Flow<Resource<TileDetail>>
    suspend fun updateTile(id: Int, request: UpdateTileRequestDto): Flow<Resource<Response>>
    suspend fun deleteTile(id: Int): Flow<Resource<Response>>
    suspend fun getEoqData(): Flow<Resource<Eoq>>
}