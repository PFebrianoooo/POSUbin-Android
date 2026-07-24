package com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation

data class DashboardDemandEoqUiState(
    // EXCEPTION
    val isNoInternet: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,

    // ORDERING COST
    val currentOrderingCost: String = "",
    val orderingCost: String = "",

    // HOLDING COST
    val currentHoldingCost: String = "",
    val holdingCost: String = "",

    // DATE
    val latestDate: String = ""

)