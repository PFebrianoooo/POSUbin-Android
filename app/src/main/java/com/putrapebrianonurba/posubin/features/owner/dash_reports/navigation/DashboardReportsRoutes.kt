package com.putrapebrianonurba.posubin.features.owner.dash_reports.navigation

sealed class DashboardReportsRoutes(val route: String) {
    // ROOT GRAPH
    object ROOT: DashboardReportsRoutes("reports_root_graph/")

    // FEED
    object FEED: DashboardReportsRoutes("reports/feed")
}