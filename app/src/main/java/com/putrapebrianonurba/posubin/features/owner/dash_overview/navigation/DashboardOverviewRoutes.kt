package com.putrapebrianonurba.posubin.features.owner.dash_overview.navigation

sealed class DashboardOverviewRoutes(val route: String) {
    // ROOT GRAPH
    object ROOT: DashboardOverviewRoutes("overview_root_graph/")

    // FEED
    object FEED: DashboardOverviewRoutes("overview/feed")
}

