package com.putrapebrianonurba.posubin.features.owner.dash_analytics.navigation

sealed class DashboardAnalyticsRoutes(val route: String) {
    // ROOT GRAPH
    object ROOT: DashboardAnalyticsRoutes("analytics_root_graph/")

    // FEED
    object FEED: DashboardAnalyticsRoutes("analytics/feed")
}