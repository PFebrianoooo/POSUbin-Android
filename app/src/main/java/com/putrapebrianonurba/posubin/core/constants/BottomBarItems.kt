package com.putrapebrianonurba.posubin.core.constants

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.automirrored.outlined.Assignment
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.automirrored.outlined.TrendingUp
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Dns
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalGroceryStore
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Dns
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.LocalGroceryStore
import com.putrapebrianonurba.posubin.core.components.navigation.BottomNavItem
import com.putrapebrianonurba.posubin.features.administration.dash_demand.navigation.DashboardDemandRoutes
import com.putrapebrianonurba.posubin.features.administration.dash_store.navigation.DashboardStoreRoutes
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.navigation.DashboardTilesRoutes
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.navigation.DashboardWarehouseRoutes
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.navigation.DashboardCashierRoutes
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.navigation.DashboardReceptionRoutes
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.navigation.DashboardTransactionRoutes
import com.putrapebrianonurba.posubin.features.owner.dash_analytics.navigation.DashboardAnalyticsRoutes
import com.putrapebrianonurba.posubin.features.owner.dash_overview.navigation.DashboardOverviewRoutes
import com.putrapebrianonurba.posubin.features.owner.dash_reports.navigation.DashboardReportsRoutes
import com.putrapebrianonurba.posubin.features.production.dash_demand.navigation.DashboardDemandRoutes as ProductionDemandRoutes
import com.putrapebrianonurba.posubin.features.production.dash_store.navigation.DashboardStoreRoutes as ProductionStoreRoutes
import com.putrapebrianonurba.posubin.features.production.dash_warehouse.navigation.DashboardWarehouseRoutes as ProductionWarehouseRoutes

object BottomBarItems {
    val ownerMenuItems = listOf(
        BottomNavItem(
            graphRoute = DashboardOverviewRoutes.ROOT.route,
            startDestinationRoute = DashboardOverviewRoutes.FEED.route,
            title = "Overview",
            icon = Icons.Outlined.Dashboard,
            selectedIcon = Icons.Filled.Dashboard
        ),
        BottomNavItem (
            graphRoute = DashboardAnalyticsRoutes.ROOT.route,
            startDestinationRoute = DashboardAnalyticsRoutes.FEED.route,
            title = "Analitik",
            icon = Icons.AutoMirrored.Outlined.TrendingUp,
            selectedIcon = Icons.AutoMirrored.Filled.TrendingUp
        ),
        BottomNavItem (
            graphRoute = DashboardReportsRoutes.ROOT.route,
            startDestinationRoute = DashboardReportsRoutes.FEED.route,
            title = "Laporan",
            icon = Icons.Outlined.Description,
            selectedIcon = Icons.Filled.Description
        ),
    )

    val administrationMenuItems = listOf(
        BottomNavItem (
            graphRoute = DashboardStoreRoutes.ROOT.route,
            startDestinationRoute = DashboardStoreRoutes.FEED.route,
            title = "Toko",
            icon = Icons.Outlined.LocalGroceryStore,
            selectedIcon = Icons.Filled.LocalGroceryStore
        ),
        BottomNavItem (
            graphRoute = DashboardWarehouseRoutes.ROOT.route,
            startDestinationRoute = DashboardWarehouseRoutes.FEED.route,
            title = "Gudang",
            icon = Icons.Outlined.Inventory2,
            selectedIcon = Icons.Filled.Inventory2
        ),
        BottomNavItem (
            graphRoute = DashboardDemandRoutes.ROOT.route,
            startDestinationRoute = DashboardDemandRoutes.FEED.route,
            title = "Permintaan",
            icon = Icons.AutoMirrored.Outlined.Assignment,
            selectedIcon = Icons.AutoMirrored.Filled.Assignment
        ),
        BottomNavItem (
            graphRoute = DashboardTilesRoutes.ROOT.route,
            startDestinationRoute = DashboardTilesRoutes.FEED.route,
            title = "Keramik",
            icon = Icons.Outlined.Dns,
            selectedIcon = Icons.Filled.Dns
        )
    )

    val productionMenuItems = listOf(
        BottomNavItem (
            graphRoute = ProductionStoreRoutes.ROOT.route,
            startDestinationRoute = ProductionStoreRoutes.FEED.route,
            title = "Toko",
            icon = Icons.Outlined.LocalGroceryStore,
            selectedIcon = Icons.Filled.LocalGroceryStore
        ),
        BottomNavItem (
            graphRoute = ProductionWarehouseRoutes.ROOT.route,
            startDestinationRoute = ProductionWarehouseRoutes.FEED.route,
            title = "Gudang",
            icon = Icons.Outlined.Inventory2,
            selectedIcon = Icons.Filled.Inventory2
        ),
        BottomNavItem (
            graphRoute = ProductionDemandRoutes.ROOT.route,
            startDestinationRoute = ProductionDemandRoutes.FEED.route,
            title = "Pengiriman",
            icon = Icons.AutoMirrored.Outlined.Assignment,
            selectedIcon = Icons.AutoMirrored.Filled.Assignment
        ),
    )

    val marketingMenuItems = listOf(
        BottomNavItem (
            graphRoute = DashboardCashierRoutes.ROOT.route,
            startDestinationRoute = DashboardCashierRoutes.FEED.route,
            title = "Home",
            icon = Icons.Outlined.Home,
            selectedIcon = Icons.Filled.Home
        ),
        BottomNavItem (
            graphRoute = DashboardTransactionRoutes.ROOT.route,
            startDestinationRoute = DashboardTransactionRoutes.FEED.route,
            title = "Transaksi",
            icon = Icons.AutoMirrored.Outlined.List,
            selectedIcon = Icons.AutoMirrored.Filled.List
        ),
        BottomNavItem (
            graphRoute = DashboardReceptionRoutes.ROOT.route,
            startDestinationRoute = DashboardReceptionRoutes.FEED.route,
            title = "Penerimaan",
            icon = Icons.AutoMirrored.Outlined.Assignment,
            selectedIcon = Icons.AutoMirrored.Filled.Assignment
        ),
    )
}