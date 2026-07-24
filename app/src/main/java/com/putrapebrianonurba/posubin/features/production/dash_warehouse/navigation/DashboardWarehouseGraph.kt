package com.putrapebrianonurba.posubin.features.production.dash_warehouse.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.putrapebrianonurba.posubin.features.production.dash_warehouse.presentation.DashboardWarehouseFeedViewModel
import com.putrapebrianonurba.posubin.features.production.dash_warehouse.ui.DashboardWarehouseFeed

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
                viewModel = viewModel
            )
        }
    }
}