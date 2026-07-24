package com.putrapebrianonurba.posubin.data.remote.api

import com.putrapebrianonurba.posubin.data.remote.dto.auth.response.AuthResponseDto
import com.putrapebrianonurba.posubin.data.remote.dto.auth.request.LoginRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequestDto
    ): Response<AuthResponseDto>
}