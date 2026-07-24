package com.putrapebrianonurba.posubin.core

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.putrapebrianonurba.posubin.core.theme.POSUbinTheme
import com.putrapebrianonurba.posubin.core.theme.SystemBars
import com.putrapebrianonurba.posubin.core.utils.common.roleRouteMapper
import com.putrapebrianonurba.posubin.features.root.RootNavigation
import com.putrapebrianonurba.posubin.features.root.RootRoutes
import com.putrapebrianonurba.posubin.features.root.presentation.AuthState
import com.putrapebrianonurba.posubin.features.root.presentation.RootViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // NAV HOST CONTROLLER
            val rootNavController = rememberNavController()

            // ROOT VIEWMODEL
            val viewModel: RootViewModel = hiltViewModel()
            val authState by viewModel.authState.collectAsState()

            POSUbinTheme {
                SystemBars()
                when(val state = authState) {
                    is AuthState.Loading -> {
                        // SPLASH
                        installSplashScreen()
                    }
                    is AuthState.Unauthenticated -> {
                        // UNAUTHENTICATED
                        RootNavigation(
                            navController = rootNavController,
                            startDestinationRoute = RootRoutes.Authentication.route
                        )
                    }
                    is AuthState.Authenticated -> {
                        // AUTHENTICATED
                        RootNavigation(
                            navController = rootNavController,
                            startDestinationRoute = roleRouteMapper(state.role)
                        )
                    }
                }
            }
        }
    }
}