package com.putrapebrianonurba.posubin.features.administration.dash_store.navigation

sealed class DashboardStoreRoutes(val route: String) {
    // ROOT GRAPH
    object ROOT: DashboardStoreRoutes("store_root_graph/")

    // FEED
    object FEED: DashboardStoreRoutes("store/feed")

    // ANALYTICS
    object ANALYTICS: DashboardStoreRoutes("store/feed/analytics")

    // ORDER HISTORY
    object ORDER_HISTORY: DashboardStoreRoutes("store/feed/order-history")

    // ORDER DETAIL
    object ORDER_HISTORY_DETAIL: DashboardStoreRoutes("store/feed/order-history/{id}") {
        fun createRoute(id: Int) = "store/feed/order-history/$id"
    }
}