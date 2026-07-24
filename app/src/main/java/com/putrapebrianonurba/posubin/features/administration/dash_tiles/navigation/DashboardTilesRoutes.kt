package com.putrapebrianonurba.posubin.features.administration.dash_tiles.navigation

sealed class DashboardTilesRoutes(val route: String) {
    // ROOT GRAPH
    object ROOT: DashboardTilesRoutes("tiles_root_graph/")

    // FEED
    object FEED: DashboardTilesRoutes("tiles/feed")

    // ADD NEW TILE
    object NEW_TILE: DashboardTilesRoutes("tiles/feed/add")

    // DETAIL
    object TILE_DETAIL: DashboardTilesRoutes("tiles/feed/tile/{id}") {
        fun createRoute(id: Int) = "tiles/feed/tile/$id"
    }
}