package com.putrapebrianonurba.posubin.features.marketing.dash_transaction.navigation

sealed class DashboardTransactionRoutes(val route: String) {
    // ROOT GRAPH
    object ROOT: DashboardTransactionRoutes("transaction_root_graph/")

    // FEED
    object FEED: DashboardTransactionRoutes("transaction/feed")

    object DETAIL: DashboardTransactionRoutes("transaction/detail/{id}"){
        fun createRoute(id: Int) = "transaction/detail/$id"
    }
}