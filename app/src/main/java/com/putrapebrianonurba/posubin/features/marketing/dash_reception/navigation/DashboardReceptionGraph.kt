package com.putrapebrianonurba.posubin.features.marketing.dash_reception.navigation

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
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionDetailViewModel
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionFeedViewModel
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.ui.DashboardReceptionDetail
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.ui.DashboardReceptionFeed

fun NavGraphBuilder.dashboardReceptionGraph(
    navHostController: NavHostController
) {
    val ANIMATION_DURATION = 400
    navigation(
        startDestination = DashboardReceptionRoutes.FEED.route,
        route = DashboardReceptionRoutes.ROOT.route
    ) {
        composable(
            route = DashboardReceptionRoutes.FEED.route,
            enterTransition = {
                fadeIn(animationSpec = tween(ANIMATION_DURATION))
            },
            exitTransition = {
                fadeOut(animationSpec = tween(ANIMATION_DURATION))
            }
        ) {
            val viewModel: DashboardReceptionFeedViewModel = hiltViewModel()

            DashboardReceptionFeed(
                viewModel = viewModel,
                onNavigateDetail = { id ->
                    navHostController.navigate(DashboardReceptionRoutes.DETAIL.createRoute(id))
                }
            )

        }

        composable(
            route = DashboardReceptionRoutes.DETAIL.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType }),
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
            val viewModel: DashboardReceptionDetailViewModel = hiltViewModel()

            DashboardReceptionDetail(
                viewModel = viewModel,
                onNavigateBack = { navHostController.popBackStack() }
            )
        }
    }
}