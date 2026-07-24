package com.putrapebrianonurba.posubin.features.owner.dash_overview.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.putrapebrianonurba.posubin.features.owner.dash_overview.presentation.DashboardOverviewFeedViewModel
import com.putrapebrianonurba.posubin.features.owner.dash_overview.ui.DashboardOverviewFeed

fun NavGraphBuilder.dashboardOverviewGraph(
    navHostController: NavHostController
) {
    val ANIMATION_DURATION = 400

    navigation(
        startDestination = DashboardOverviewRoutes.FEED.route,
        route = DashboardOverviewRoutes.ROOT.route
    ) {
        composable(
            route = DashboardOverviewRoutes.FEED.route,
            enterTransition = {
                fadeIn(animationSpec = tween(ANIMATION_DURATION))
            },
            exitTransition = {
                fadeOut(animationSpec = tween(ANIMATION_DURATION))
            }
        ) {
            val viewModel: DashboardOverviewFeedViewModel = hiltViewModel()

            DashboardOverviewFeed(
                viewModel = viewModel
            )
        }
    }
}