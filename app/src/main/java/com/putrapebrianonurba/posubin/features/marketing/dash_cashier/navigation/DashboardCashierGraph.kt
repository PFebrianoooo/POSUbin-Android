package com.putrapebrianonurba.posubin.features.marketing.dash_cashier.navigation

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
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierAnalyticsViewModel
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierCartViewModel
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierDetailViewModel
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierFeedViewModel
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.ui.DashboardCashierAnalytics
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.ui.DashboardCashierCart
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.ui.DashboardCashierCheckout
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.ui.DashboardCashierDetail
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.ui.DashboardCashierFeed

fun NavGraphBuilder.dashboardCashierGraph(
    navHostController: NavHostController
) {
    val ANIMATION_DURATION = 400

    navigation(
        startDestination = DashboardCashierRoutes.FEED.route,
        route = DashboardCashierRoutes.ROOT.route
    ) {
        composable(
            route = DashboardCashierRoutes.FEED.route,
            enterTransition = {
                fadeIn(animationSpec = tween(ANIMATION_DURATION))
            },
            exitTransition = {
                fadeOut(animationSpec = tween(ANIMATION_DURATION))
            }
        ) {
            val viewModel: DashboardCashierFeedViewModel = hiltViewModel()

            DashboardCashierFeed(
                viewModel = viewModel,
                onSearchClick = {  },
                onNavigateCart = { navHostController.navigate(DashboardCashierRoutes.CART.route) },
                onNavigateAnalytics = { navHostController.navigate(DashboardCashierRoutes.ANALYTICS.route) },
                onNavigateDetail = { id ->
                    navHostController.navigate(DashboardCashierRoutes.DETAIL.createRoute(id))
                }
            )
        }

        composable(
            route = DashboardCashierRoutes.DETAIL.route,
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
            val viewModel: DashboardCashierDetailViewModel = hiltViewModel()

            DashboardCashierDetail(
                viewModel = viewModel,
                onNavigateBack = { navHostController.popBackStack() }
            )
        }

        composable(
            route = DashboardCashierRoutes.ANALYTICS.route,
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
            val viewModel: DashboardCashierAnalyticsViewModel = hiltViewModel()

            DashboardCashierAnalytics(
                viewModel = viewModel,
                onNavigateBack = { navHostController.popBackStack() }
            )
        }

        composable(
            route = DashboardCashierRoutes.CART.route,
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
            val viewModel: DashboardCashierCartViewModel = hiltViewModel()

            DashboardCashierCart(
                viewModel = viewModel,
                onNavigateBack = { navHostController.popBackStack() },
                onNavigateCheckout = { navHostController.navigate(DashboardCashierRoutes.CHECKOUT.route) }
            )
        }

        composable(
            route = DashboardCashierRoutes.CHECKOUT.route,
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
            val viewModel: DashboardCashierCartViewModel = hiltViewModel()

            DashboardCashierCheckout(
                viewModel = viewModel,
                onNavigateBack = { navHostController.popBackStack() },
                onNavigateTransaction = {
                    navHostController.navigate(DashboardCashierRoutes.FEED.route) {
                        popUpTo(DashboardCashierRoutes.CART.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}