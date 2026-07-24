package com.putrapebrianonurba.posubin.features.marketing.dash_transaction.navigation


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
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionDetailViewModel
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionFeedViewModel
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.ui.DashboardTransactionDetail
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.ui.DashboardTransactionFeed

fun NavGraphBuilder.dashboardTransactionGraph(
    navHostController: NavHostController
) {
    val ANIMATION_DURATION = 400

    navigation(
        startDestination = DashboardTransactionRoutes.FEED.route,
        route = DashboardTransactionRoutes.ROOT.route
    ) {
        composable(
            route = DashboardTransactionRoutes.FEED.route,
            enterTransition = {
                fadeIn(animationSpec = tween(ANIMATION_DURATION))
            },
            exitTransition = {
                fadeOut(animationSpec = tween(ANIMATION_DURATION))
            }
        ) {
            val viewModel: DashboardTransactionFeedViewModel = hiltViewModel()

            DashboardTransactionFeed(
                viewModel = viewModel,
                onNavigateDetail = { id ->
                    navHostController.navigate(DashboardTransactionRoutes.DETAIL.createRoute(id))
                }
            )
        }

        composable(
            route = DashboardTransactionRoutes.DETAIL.route,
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
            val viewModel: DashboardTransactionDetailViewModel = hiltViewModel()

            DashboardTransactionDetail(
                viewModel = viewModel,
                onNavigateBack = { navHostController.popBackStack() }
            )

        }
    }
}