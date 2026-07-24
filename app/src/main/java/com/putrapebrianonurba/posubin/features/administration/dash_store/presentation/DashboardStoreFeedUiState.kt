package com.putrapebrianonurba.posubin.features.administration.dash_store.presentation

import com.putrapebrianonurba.posubin.domain.model.inventory.response.StoreInventory

data class DashboardStoreFeedUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // DATA
    val showOptions: Int = 0,
    val inventories: List<StoreInventory> = emptyList()
)

