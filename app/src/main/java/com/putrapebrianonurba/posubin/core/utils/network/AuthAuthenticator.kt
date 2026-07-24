package com.putrapebrianonurba.posubin.core.utils.network

import com.putrapebrianonurba.posubin.data.local.SessionManager
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import javax.inject.Inject

class AuthAuthenticator @Inject constructor(
    private val sessionManager: SessionManager
) : Authenticator {
    override fun authenticate(route: Route?, response: Response): Request? {
        if (response.code == 401) {
            runBlocking { sessionManager.clearSession() }
            return null
        }
        return null
    }
}