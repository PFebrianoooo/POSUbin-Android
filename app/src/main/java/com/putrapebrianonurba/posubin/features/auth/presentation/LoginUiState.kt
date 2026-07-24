package com.putrapebrianonurba.posubin.features.auth.presentation

data class LoginUiState (
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val username: String = "",
    val password: String = "",
    val role: String = ""

)