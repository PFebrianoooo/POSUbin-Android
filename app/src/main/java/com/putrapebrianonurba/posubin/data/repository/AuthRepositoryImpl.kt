package com.putrapebrianonurba.posubin.data.repository

import android.content.Context
import com.putrapebrianonurba.posubin.core.constants.NetworkErrors
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.core.utils.network.networkMonitorIsConnected
import com.putrapebrianonurba.posubin.data.local.SessionManager
import com.putrapebrianonurba.posubin.data.remote.api.AuthApi
import com.putrapebrianonurba.posubin.data.remote.dto.auth.response.AuthResponseDto
import com.putrapebrianonurba.posubin.data.remote.dto.auth.request.LoginRequestDto
import com.putrapebrianonurba.posubin.domain.repository.AuthRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val authApi: AuthApi,
    private val sessionManager: SessionManager,
) : AuthRepository {
    override val tokenFlow: Flow<String?> = sessionManager.token

    override val role: Flow<String?> = sessionManager.role

    override suspend fun login(
        username: String,
        password: String
    ): Flow<Resource<AuthResponseDto>> {
        return flow {
            // LOADING
            emit(Resource.Loading(true))

            // CHECK CONNECTION AVAILABILITY
            if (!networkMonitorIsConnected(context)) {
                emit(Resource.NoInternet(true))
                emit(Resource.Loading(false))
                emit(Resource.Error(NetworkErrors.NO_INTERNET.message))
                return@flow
            }

            // DISABLE NETWORK CONNECTION TIMEOUT
            emit(Resource.NoInternet(false))

            // REQUEST LOGIN API
            try {
                val response = authApi.login(request = LoginRequestDto(username, password))
                if (response.isSuccessful) {
                    response.body()?.let { data ->
                        saveSession(
                            token = data.token,
                            role = data.user.role
                        )
                        emit(Resource.Success(data))
                    }
                } else {
                    emit(Resource.Error(NetworkErrors.INVALID_USERNAME_OR_PASSWORD.message))
                }
            } catch (_: IOException) {
                emit(Resource.Error(NetworkErrors.UNSTABLE_CONNECTION.message))
            } catch (_: HttpException) {
                emit(Resource.Error(NetworkErrors.HTTP_ERROR.message))
            } catch (_: Exception) {
                emit(Resource.Error(NetworkErrors.UNKNOWN.message))
            } finally {
                emit(Resource.Loading(false))
            }
        }
    }

    override suspend fun saveSession(token: String, role: String) {
        sessionManager.saveSession(
            token = token,
            role = role
        )
    }

    override suspend fun clearSession() {
        sessionManager.clearSession()
    }

}