package com.putrapebrianonurba.posubin.features.production.dash_store.navigation

import androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreAnalyticsViewModel
import com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreFeedViewModel
import com.putrapebrianonurba.posubin.features.production.dash_store.ui.DashboardStoreAnalytics
import com.putrapebrianonurba.posubin.features.production.dash_store.ui.DashboardStoreFeed

fun NavGraphBuilder.dashboardStoreGraph(
    navHostController: NavHostController
) {
    val ANIMATION_DURATION = 400

    navigation(
        startDestination = DashboardStoreRoutes.FEED.route,
        route = DashboardStoreRoutes.ROOT.route
    ) {
        composable(
            route = DashboardStoreRoutes.FEED.route,
            enterTransition = {
                fadeIn(animationSpec = tween(ANIMATION_DURATION))
            },
            exitTransition = {
                fadeOut(animationSpec = tween(ANIMATION_DURATION))
            }
        ) {
            val viewModel: DashboardStoreFeedViewModel = hiltViewModel()

            DashboardStoreFeed(
                viewModel = viewModel,
                onNavigateAnalytics = { navHostController.navigate(DashboardStoreRoutes.ANALYTICS.route) },
            )
        }
    }

    composable(
        route = DashboardStoreRoutes.ANALYTICS.route,
        enterTransition = {
            slideIntoContainer(
                towards = SlideDirection.Left,
                animationSpec = tween(ANIMATION_DURATION)
            )
        },
        exitTransition = {
            fadeOut(animationSpec = tween(ANIMATION_DURATION))
        },
        popEnterTransition = {
            fadeIn(animationSpec = tween(ANIMATION_DURATION))
        },
        popExitTransition = {
            slideOutOfContainer(
                towards = SlideDirection.Right,
                animationSpec = tween(ANIMATION_DURATION)
            )
        }
    ) {
        val viewModel: DashboardStoreAnalyticsViewModel = hiltViewModel()

        DashboardStoreAnalytics(
            viewModel = viewModel,
            onNavigateBack = { navHostController.popBackStack() }
        )

    }
}