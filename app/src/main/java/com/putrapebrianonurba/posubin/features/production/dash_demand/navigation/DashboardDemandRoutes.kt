package com.putrapebrianonurba.posubin.features.production.dash_demand.navigation

sealed class DashboardDemandRoutes(val route: String) {
    // ROOT GRAPH
    object ROOT: DashboardDemandRoutes("demand_root_graph/")

    // FEED
    object FEED: DashboardDemandRoutes("demand/feed")

    // DEMAND HISTORY DETAIL
    object DEMAND_DETAIL: DashboardDemandRoutes("demand/feed/{id}") {
        fun createRoute(id: Int) = "demand/feed/$id"
    }
}