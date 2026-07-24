package com.putrapebrianonurba.posubin.features.marketing.dash_reception.navigation

sealed class DashboardReceptionRoutes(val route: String) {
    // ROOT GRAPH
    object ROOT: DashboardReceptionRoutes("reception_root_graph/")

    // FEED
    object FEED: DashboardReceptionRoutes("reception/feed")

    object DETAIL: DashboardReceptionRoutes("reception/detail/{id}"){
        fun createRoute(id: Int) = "reception/detail/$id"
    }
}