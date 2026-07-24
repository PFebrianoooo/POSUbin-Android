package com.putrapebrianonurba.posubin.features.marketing.dash_cashier.navigation

sealed class DashboardCashierRoutes(val route: String) {
    // ROOT GRAPH
    object ROOT: DashboardCashierRoutes("cashier_root_graph/")

    // FEED
    object FEED: DashboardCashierRoutes("cashier/feed")

    // DETAIL
    object DETAIL: DashboardCashierRoutes("cashier/detail/{id}") {
        fun createRoute(id: Int) = "cashier/detail/$id"
    }

    // ANALYTICS
    object ANALYTICS: DashboardCashierRoutes("cashier/feed/analytics")

    // CART
    object CART: DashboardCashierRoutes("cashier/feed/cart")

    object CHECKOUT: DashboardCashierRoutes("cashier/feed/cart/checkout")
}