package com.putrapebrianonurba.posubin.features.owner.dash_reports.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.putrapebrianonurba.posubin.features.owner.dash_reports.presentation.DashboardReportsFeedViewModel
import com.putrapebrianonurba.posubin.features.owner.dash_reports.ui.DashboardReportsFeed

fun NavGraphBuilder.dashboardReportsGraph(
    navHostController: NavHostController
) {
    val ANIMATION_DURATION = 400

    navigation(
        startDestination = DashboardReportsRoutes.FEED.route,
        route = DashboardReportsRoutes.ROOT.route
    ) {
        composable(
            route = DashboardReportsRoutes.FEED.route,
            enterTransition = {
                fadeIn(animationSpec = tween(ANIMATION_DURATION))
            },
            exitTransition = {
                fadeOut(animationSpec = tween(ANIMATION_DURATION))
            }
        ) {
            val viewModel: DashboardReportsFeedViewModel = hiltViewModel()

            DashboardReportsFeed(
                viewModel = viewModel
            )
        }
    }
}