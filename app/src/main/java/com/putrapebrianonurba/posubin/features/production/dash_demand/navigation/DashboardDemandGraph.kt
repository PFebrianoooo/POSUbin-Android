package com.putrapebrianonurba.posubin.features.production.dash_demand.navigation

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
import com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandDetailViewModel
import com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandFeedViewModel
import com.putrapebrianonurba.posubin.features.production.dash_demand.ui.DashboardDemandDetail
import com.putrapebrianonurba.posubin.features.production.dash_demand.ui.DashboardDemandFeed

fun NavGraphBuilder.dashboardDemandGraph(
    navHostController: NavHostController
) {
    val ANIMATION_DURATION = 400

    navigation(
        startDestination = DashboardDemandRoutes.FEED.route,
        route = DashboardDemandRoutes.ROOT.route
    ) {
        composable(
            route = DashboardDemandRoutes.FEED.route,
            enterTransition = {
                fadeIn(animationSpec = tween(ANIMATION_DURATION))
            },
            exitTransition = {
                fadeOut(animationSpec = tween(ANIMATION_DURATION))
            }
        ) {
            val viewModel: DashboardDemandFeedViewModel = hiltViewModel()

            DashboardDemandFeed(
                viewModel = viewModel,
                onNavigateDetail = { id ->
                    navHostController.navigate(DashboardDemandRoutes.DEMAND_DETAIL.createRoute(id))
                }
            )

        }

        composable(
            route = DashboardDemandRoutes.DEMAND_DETAIL.route,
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
            val viewModel: DashboardDemandDetailViewModel = hiltViewModel()

            DashboardDemandDetail(
                viewModel = viewModel,
                onNavigateBack = { navHostController.popBackStack() }
            )
        }
    }
}