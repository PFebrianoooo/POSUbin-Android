package com.putrapebrianonurba.posubin.features.administration.dash_store.navigation

import androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreAnalyticsViewModel
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreFeedViewModel
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreOrderHistoryDetailViewModel
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreOrderHistoryViewModel
import com.putrapebrianonurba.posubin.features.administration.dash_store.ui.DashboardStoreAnalytics
import com.putrapebrianonurba.posubin.features.administration.dash_store.ui.DashboardStoreFeed
import com.putrapebrianonurba.posubin.features.administration.dash_store.ui.DashboardStoreOrderHistory
import com.putrapebrianonurba.posubin.features.administration.dash_store.ui.DashboardStoreOrderHistoryDetail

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
                onNavigateTransaction = { navHostController.navigate(DashboardStoreRoutes.ORDER_HISTORY.route) }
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

    composable(
        route = DashboardStoreRoutes.ORDER_HISTORY.route,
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

        val viewModel: DashboardStoreOrderHistoryViewModel = hiltViewModel()

        DashboardStoreOrderHistory(
            viewModel = viewModel,
            onNavigateBack = { navHostController.popBackStack() },
            onNavigateDetail = { id ->
                navHostController.navigate(DashboardStoreRoutes.ORDER_HISTORY_DETAIL.createRoute(id))
            }
        )

    }

    composable(
        route = DashboardStoreRoutes.ORDER_HISTORY_DETAIL.route,
        arguments = listOf(navArgument("id") { type = NavType.IntType }),
        enterTransition = {
            slideIntoContainer(
                towards = SlideDirection.Left,
                animationSpec = tween(ANIMATION_DURATION)
            )
        },
        exitTransition = {
            slideOutOfContainer(
                towards = SlideDirection.Left,
                animationSpec = tween(ANIMATION_DURATION)
            )
        },
        popEnterTransition = {
            slideIntoContainer(
                towards = SlideDirection.Right,
                animationSpec = tween(ANIMATION_DURATION)
            )
        },
        popExitTransition = {
            slideOutOfContainer(
                towards = SlideDirection.Right,
                animationSpec = tween(ANIMATION_DURATION)
            )
        }
    ) {
        val viewModel: DashboardStoreOrderHistoryDetailViewModel = hiltViewModel()

        DashboardStoreOrderHistoryDetail(
            viewModel = viewModel,
            onNavigateBack = { navHostController.popBackStack() }
        )
    }
}