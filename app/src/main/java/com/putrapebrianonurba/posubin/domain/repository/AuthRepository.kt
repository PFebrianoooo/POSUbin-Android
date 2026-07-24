package com.putrapebrianonurba.posubin.domain.repository


import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.data.remote.dto.auth.response.AuthResponseDto
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val tokenFlow: Flow<String?>
    val role: Flow<String?>
    suspend fun login(username: String, password: String): Flow<Resource<AuthResponseDto>>
    suspend fun saveSession(token: String, role: String)
    suspend fun clearSession()
}