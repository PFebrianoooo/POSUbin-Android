package com.putrapebrianonurba.posubin.features.administration.dash_demand.navigation

sealed class DashboardDemandRoutes(val route: String) {
    // ROOT GRAPH
    object ROOT: DashboardDemandRoutes("demand_root_graph/")

    // FEED
    object FEED: DashboardDemandRoutes("demand/feed")

    object DETAIL: DashboardDemandRoutes("demand/detail/{id}") {
        fun createRoute(id: Int) = "demand/detail/$id"
    }

    // MANAGE EOQ PARAMS
    object MANAGE_EOQ_PARAMS: DashboardDemandRoutes("demand/manage_eoq_params")

    // CART
    object CART: DashboardDemandRoutes("demand/cart")
}