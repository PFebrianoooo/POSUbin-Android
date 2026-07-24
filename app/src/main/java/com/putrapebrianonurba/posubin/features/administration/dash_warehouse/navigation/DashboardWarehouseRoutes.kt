package com.putrapebrianonurba.posubin.features.administration.dash_warehouse.navigation

sealed class DashboardWarehouseRoutes(val route: String) {
    // ROOT GRAPH
    object ROOT: DashboardWarehouseRoutes("warehouse_root_graph/")

    // FEED
    object FEED: DashboardWarehouseRoutes("warehouse/feed")

    // DEMAND HISTORY & PROGRESS
    object DEMAND_HISTORY: DashboardWarehouseRoutes("warehouse/demand_history")
    object DEMAND_HISTORY_DETAIL: DashboardWarehouseRoutes("warehouse/demand_history/{id}") {
        fun createRoute(id: Int) = "warehouse/demand_history/$id"
    }
}