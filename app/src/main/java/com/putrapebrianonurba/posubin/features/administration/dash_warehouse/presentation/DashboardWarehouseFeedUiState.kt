package com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation

import com.putrapebrianonurba.posubin.domain.model.inventory.response.WarehouseInventory

data class DashboardWarehouseFeedUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val showOptions: Int = 0,
    val inventories: List<WarehouseInventory> = emptyList()
)

