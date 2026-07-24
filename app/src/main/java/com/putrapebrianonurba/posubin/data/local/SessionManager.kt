package com.putrapebrianonurba.posubin.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "auth_prefs")

class SessionManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    val token: Flow<String?> =
        context.dataStore.data.map {
            it[TOKEN_KEY]
        }

    val role: Flow<String?> =
        context.dataStore.data.map {
            it[USER_ROLE_KEY]
        }

    suspend fun saveSession(token: String, role: String) {
        context.dataStore.edit { prefs ->
            prefs[TOKEN_KEY] = token
            prefs[USER_ROLE_KEY] = role
        }
    }

    suspend fun clearSession() {
        context.dataStore.edit { it.clear() }
    }

    companion object {
        val TOKEN_KEY = stringPreferencesKey("jwt_token")
        val USER_ROLE_KEY = stringPreferencesKey("user_role")
    }
}
