package com.putrapebrianonurba.posubin.features.auth.navigation

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.putrapebrianonurba.posubin.core.utils.common.roleRouteMapper
import com.putrapebrianonurba.posubin.features.auth.presentation.LoginViewModel
import com.putrapebrianonurba.posubin.features.auth.ui.LoginScreen
import com.putrapebrianonurba.posubin.features.root.RootRoutes

fun NavGraphBuilder.authGraph(
    navController: NavHostController
) {
    navigation(
        route = RootRoutes.Authentication.route,
        startDestination = AuthRoutes.LOGIN.route
    ) {
        composable(
            route = AuthRoutes.LOGIN.route,
        ) {
            val viewModel: LoginViewModel = hiltViewModel()
            LoginScreen(
                viewModel = viewModel,
                onLoginSuccess = { role ->
                    val destination = roleRouteMapper(role)
                    navController.navigate(destination) {
                        popUpTo(RootRoutes.Authentication.route) {
                            inclusive = true
                        }
                    }
                }
            )

        }
    }
}