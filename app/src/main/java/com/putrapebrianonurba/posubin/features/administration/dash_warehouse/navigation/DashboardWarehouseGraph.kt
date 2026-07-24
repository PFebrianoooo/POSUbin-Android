package com.putrapebrianonurba.posubin.features.administration.dash_warehouse.navigation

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
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseDemandHistoryDetailViewModel
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseDemandHistoryViewModel
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseFeedViewModel
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.ui.DashboardWarehouseDemandHistory
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.ui.DashboardWarehouseDemandHistoryDetail
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.ui.DashboardWarehouseFeed

fun NavGraphBuilder.dashboardWarehouseGraph(
    navHostController: NavHostController
) {
    val ANIMATION_DURATION = 400

    navigation(
        startDestination = DashboardWarehouseRoutes.FEED.route,
        route = DashboardWarehouseRoutes.ROOT.route
    ) {
        composable(
            route = DashboardWarehouseRoutes.FEED.route,
            enterTransition = {
                fadeIn(animationSpec = tween(ANIMATION_DURATION))
            },
            exitTransition = {
                fadeOut(animationSpec = tween(ANIMATION_DURATION))
            }
        ) {
            val viewModel: DashboardWarehouseFeedViewModel = hiltViewModel()

            DashboardWarehouseFeed(
                viewModel = viewModel,
                onNavigateDemandRequest = {
                    navHostController.navigate(DashboardWarehouseRoutes.DEMAND_HISTORY.route)
                }
            )
        }
    }

    composable(
        route = DashboardWarehouseRoutes.DEMAND_HISTORY.route,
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
        val viewModel: DashboardWarehouseDemandHistoryViewModel = hiltViewModel()

        DashboardWarehouseDemandHistory(
            viewModel = viewModel,
            onNavigateBack = { navHostController.popBackStack() },
            onNavigateDetail = { id ->
                 navHostController.navigate(
                     DashboardWarehouseRoutes.DEMAND_HISTORY_DETAIL.createRoute(id)
                 )
            }
        )
    }

    composable(
        route = DashboardWarehouseRoutes.DEMAND_HISTORY_DETAIL.route,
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
        val viewModel: DashboardWarehouseDemandHistoryDetailViewModel = hiltViewModel()

        DashboardWarehouseDemandHistoryDetail(
            viewModel = viewModel,
            onNavigateBack = { navHostController.popBackStack() }
        )
    }
}