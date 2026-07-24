package com.putrapebrianonurba.posubin.features.auth.navigation

sealed class AuthRoutes(val route: String) {
    object LOGIN: AuthRoutes("auth")
}