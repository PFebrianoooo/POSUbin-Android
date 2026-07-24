package com.putrapebrianonurba.posubin.features.owner.root

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.putrapebrianonurba.posubin.features.owner.dash_analytics.navigation.dashboardAnalyticsGraph
import com.putrapebrianonurba.posubin.features.owner.dash_overview.navigation.DashboardOverviewRoutes
import com.putrapebrianonurba.posubin.features.owner.dash_overview.navigation.dashboardOverviewGraph
import com.putrapebrianonurba.posubin.features.owner.dash_reports.navigation.dashboardReportsGraph

@Composable
fun OwnerRootNavigation (
    navHostController: NavHostController,
    paddingValues: PaddingValues
    ) {
        NavHost(
            navController = navHostController,
            startDestination = DashboardOverviewRoutes.ROOT.route,
            modifier = Modifier.background(MaterialTheme.colorScheme.background)
        ) {
            dashboardOverviewGraph(navHostController)
            dashboardAnalyticsGraph(navHostController)
            dashboardReportsGraph(navHostController)
        }
}