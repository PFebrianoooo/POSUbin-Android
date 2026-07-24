package com.putrapebrianonurba.posubin.features.administration.dash_tiles.navigation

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
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesFeedViewModel
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesNewTileViewModel
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesTileDetailViewModel
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.ui.DashboardTilesFeed
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.ui.DashboardTilesNewTile
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.ui.DashboardTilesTileDetail

fun NavGraphBuilder.dashboardTilesGraph(
    navHostController: NavHostController
) {
    val ANIMATION_DURATION = 400

    navigation(
        startDestination = DashboardTilesRoutes.FEED.route,
        route = DashboardTilesRoutes.ROOT.route
    ) {
        composable(
            route = DashboardTilesRoutes.FEED.route,
            enterTransition = {
                fadeIn(animationSpec = tween(ANIMATION_DURATION))
            },
            exitTransition = {
                fadeOut(animationSpec = tween(ANIMATION_DURATION))
            }
        ) {
            val viewModel: DashboardTilesFeedViewModel = hiltViewModel()

            DashboardTilesFeed(
                viewModel = viewModel,
                onNavigateAddNewTile = { navHostController.navigate(DashboardTilesRoutes.NEW_TILE.route) },
                onNavigateDetail = { id ->
                    navHostController.navigate(DashboardTilesRoutes.TILE_DETAIL.createRoute(id))
                }
            )
        }

        composable(
            route = DashboardTilesRoutes.NEW_TILE.route,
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
            val viewModel: DashboardTilesNewTileViewModel = hiltViewModel()

            DashboardTilesNewTile(
                viewModel = viewModel,
                onNavigateBack = { navHostController.popBackStack() }
            )
        }

        composable(
            route = DashboardTilesRoutes.TILE_DETAIL.route,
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
            val viewModel: DashboardTilesTileDetailViewModel = hiltViewModel()

            DashboardTilesTileDetail(
                viewModel = viewModel,
                onNavigateBack = { navHostController.popBackStack() }
            )
        }

    }
}