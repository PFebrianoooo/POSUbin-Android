package com.putrapebrianonurba.posubin.features.marketing.root

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.navigation.DashboardCashierRoutes
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.navigation.dashboardCashierGraph
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.navigation.dashboardReceptionGraph
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.navigation.dashboardTransactionGraph

@Composable
fun MarketingRootNavigation(
    navHostController: NavHostController,
    paddingValues: PaddingValues
) {
    NavHost(
        navController = navHostController,
        startDestination = DashboardCashierRoutes.ROOT.route,
        modifier = Modifier.background(MaterialTheme.colorScheme.background)
    ) {
        dashboardCashierGraph(navHostController)
        dashboardTransactionGraph(navHostController)
        dashboardReceptionGraph(navHostController)
    }
}