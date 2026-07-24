package com.putrapebrianonurba.posubin.features.owner.dash_analytics.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.putrapebrianonurba.posubin.features.owner.dash_analytics.presentation.DashboardAnalyticsFeedViewModel
import com.putrapebrianonurba.posubin.features.owner.dash_analytics.ui.DashboardAnalyticsFeed

fun NavGraphBuilder.dashboardAnalyticsGraph(
    navHostController: NavHostController
) {
    val ANIMATION_DURATION = 400

    navigation(
        startDestination = DashboardAnalyticsRoutes.FEED.route,
        route = DashboardAnalyticsRoutes.ROOT.route
    ) {
        composable(
            route = DashboardAnalyticsRoutes.FEED.route,
            enterTransition = {
                fadeIn(animationSpec = tween(ANIMATION_DURATION))
            },
            exitTransition = {
                fadeOut(animationSpec = tween(ANIMATION_DURATION))
            }
        ) {
            val viewModel: DashboardAnalyticsFeedViewModel = hiltViewModel()

            DashboardAnalyticsFeed(
                viewModel = viewModel
            )
        }
    }
}