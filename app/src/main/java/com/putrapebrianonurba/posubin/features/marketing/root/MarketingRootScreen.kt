package com.putrapebrianonurba.posubin.features.marketing.root

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.putrapebrianonurba.posubin.core.components.navigation.BottomNavigationBar
import com.putrapebrianonurba.posubin.core.constants.BottomBarItems

@Composable
fun MarketingRootScreen() {
    // NAV CONTROLLER STATE
    val navController = rememberNavController()

    // GETTING CURRENT BACKSTACK ENTRY
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    // PICK ROUTES WHERE BOTTOM BAR MUST SHOWN
    val topLevelRoutes = BottomBarItems.marketingMenuItems.map { it.startDestinationRoute }.toSet()

    // SHOW BOTTOM BAR ONLY IN TOP LEVEL ROUTES
    val showBottomBar = currentDestination?.route in topLevelRoutes

    // SCAFFOLD
    Scaffold(
        bottomBar = { if (showBottomBar)
            BottomNavigationBar(
                navController,
                BottomBarItems.marketingMenuItems,
                currentDestination
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        MarketingRootNavigation(navController, paddingValues)
    }
}