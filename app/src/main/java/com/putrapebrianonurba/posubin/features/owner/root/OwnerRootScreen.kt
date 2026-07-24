package com.putrapebrianonurba.posubin.features.owner.root

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.putrapebrianonurba.posubin.core.components.navigation.BottomNavigationBar
import com.putrapebrianonurba.posubin.core.constants.BottomBarItems

@Composable
fun OwnerRootScreen() {
    // NAV CONTROLLER STATE
    val navController = rememberNavController()

    // GETTING CURRENT ENTRY FOR BACKSTACK
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    // PICK ROUTES WHERE BOTTOM BAR MUST SHOWN
    val topLevelRoutes = BottomBarItems.ownerMenuItems.map { it.startDestinationRoute }.toSet()

    // SHOW BOTTOM BAR ONLY IN TOP LEVEL ROUTES
    val showBottomBar = currentDestination?.route in topLevelRoutes

    // SCAFFOLD
    Scaffold(
        bottomBar = { if (showBottomBar)
            BottomNavigationBar(
                navController,
                BottomBarItems.ownerMenuItems,
                currentDestination
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        OwnerRootNavigation(navController, paddingValues)
    }
}