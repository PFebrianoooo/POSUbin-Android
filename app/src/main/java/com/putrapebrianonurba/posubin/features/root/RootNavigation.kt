package com.putrapebrianonurba.posubin.features.root

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.putrapebrianonurba.posubin.features.administration.root.AdministrationRootScreen
import com.putrapebrianonurba.posubin.features.auth.navigation.authGraph
import com.putrapebrianonurba.posubin.features.marketing.root.MarketingRootScreen
import com.putrapebrianonurba.posubin.features.owner.root.OwnerRootScreen
import com.putrapebrianonurba.posubin.features.production.root.ProductionRootScreen

@Composable
fun RootNavigation(
    navController: NavHostController,
    startDestinationRoute: String
) {
    NavHost(
        navController = navController,
        startDestination = startDestinationRoute
    ) {
        // AUTHENTICATION
        authGraph(navController)

        // OWNER
        composable(RootRoutes.Owner.route) { OwnerRootScreen() }

        // ADMINISTRATION
        composable(RootRoutes.Administration.route) { AdministrationRootScreen() }

        // PRODUCTION
        composable(RootRoutes.Production.route) { ProductionRootScreen() }

        // MARKETING
        composable(RootRoutes.Marketing.route) { MarketingRootScreen() }
    }
}