package com.putrapebrianonurba.posubin.features.administration.root

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.putrapebrianonurba.posubin.features.administration.dash_demand.navigation.dashboardDemandGraph
import com.putrapebrianonurba.posubin.features.administration.dash_store.navigation.DashboardStoreRoutes
import com.putrapebrianonurba.posubin.features.administration.dash_store.navigation.dashboardStoreGraph
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.navigation.dashboardTilesGraph
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.navigation.dashboardWarehouseGraph

@Composable
fun AdministrationRootNavigation(
    navHostController: NavHostController,
    paddingValues: PaddingValues
) {
    NavHost(
        navController = navHostController,
        startDestination = DashboardStoreRoutes.ROOT.route,
        modifier = Modifier.background(MaterialTheme.colorScheme.background),
    ) {
        dashboardStoreGraph(navHostController)
        dashboardWarehouseGraph(navHostController)
        dashboardDemandGraph(navHostController)
        dashboardTilesGraph(navHostController)
    }
}