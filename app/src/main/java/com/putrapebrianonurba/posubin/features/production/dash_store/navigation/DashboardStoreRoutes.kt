package com.putrapebrianonurba.posubin.features.production.dash_store.navigation

sealed class DashboardStoreRoutes(val route: String) {
    // ROOT GRAPH
    object ROOT: DashboardStoreRoutes("store_root_graph/")

    // FEED
    object FEED: DashboardStoreRoutes("store/feed")

    // ANALYTICS
    object ANALYTICS: DashboardStoreRoutes("store/feed/analytics")
}