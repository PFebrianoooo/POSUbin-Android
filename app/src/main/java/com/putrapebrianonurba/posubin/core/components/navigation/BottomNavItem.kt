package com.putrapebrianonurba.posubin.core.components.navigation

import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val graphRoute: String,
    val startDestinationRoute: String,
    val title: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector
)
