package com.putrapebrianonurba.posubin.features.administration.dash_demand.navigation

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
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandCartViewModel
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandDetailViewModel
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandEoqViewModel
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandFeedViewModel
import com.putrapebrianonurba.posubin.features.administration.dash_demand.ui.DashboardDemandCart
import com.putrapebrianonurba.posubin.features.administration.dash_demand.ui.DashboardDemandDetail
import com.putrapebrianonurba.posubin.features.administration.dash_demand.ui.DashboardDemandEoq
import com.putrapebrianonurba.posubin.features.administration.dash_demand.ui.DashboardDemandFeed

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
                onSearchClick = {

                },
                onNavigateCart = {
                    navHostController.navigate(DashboardDemandRoutes.CART.route)
                },
                onNavigateDetail = { id ->
                    navHostController.navigate(DashboardDemandRoutes.DETAIL.createRoute(id))
                },
                onNavigateEoqParameters = {
                    navHostController.navigate(DashboardDemandRoutes.MANAGE_EOQ_PARAMS.route)
                }
            )
        }

        composable(
            route = DashboardDemandRoutes.DETAIL.route,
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

        composable(
            route = DashboardDemandRoutes.CART.route,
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
            val viewModel: DashboardDemandCartViewModel = hiltViewModel()

            DashboardDemandCart(
                viewModel = viewModel,
                onNavigateBack = { navHostController.popBackStack() }
            )
        }

        composable(
            route = DashboardDemandRoutes.MANAGE_EOQ_PARAMS.route,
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
            val viewModel: DashboardDemandEoqViewModel = hiltViewModel()

            DashboardDemandEoq(
                viewModel = viewModel,
                onNavigateBack = { navHostController.popBackStack() }
            )
        }
    }

}