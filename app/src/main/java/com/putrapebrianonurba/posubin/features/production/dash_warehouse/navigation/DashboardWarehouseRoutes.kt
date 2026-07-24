package com.putrapebrianonurba.posubin.features.production.dash_warehouse.navigation

sealed class DashboardWarehouseRoutes(val route: String) {

    // ROOT GRAPH
    object ROOT: DashboardWarehouseRoutes("warehouse_root_graph/")

    // FEED
    object FEED: DashboardWarehouseRoutes("warehouse/feed")
}
