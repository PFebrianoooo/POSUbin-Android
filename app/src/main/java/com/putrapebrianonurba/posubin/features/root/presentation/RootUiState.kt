package com.putrapebrianonurba.posubin.features.root.presentation

sealed interface AuthState {
    data object Loading : AuthState
    data object Unauthenticated : AuthState
    data class Authenticated(val role: String) : AuthState
}