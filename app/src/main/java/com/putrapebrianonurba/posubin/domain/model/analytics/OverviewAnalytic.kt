package com.putrapebrianonurba.posubin.domain.model.analytics

data class OverviewAnalytic (
    val totalRevenue: Int,
    val totalCompletedTransactions: Int,
    val totalProductsSold: Int,
    val bestSellingProduct: String,
    val averageRevenuePerTransaction: Int,
    val averageQtyPerTransaction: Double,
    val totalUniqueCustomers: Int,
    val popularPaymentMethod: String,
    val totalActiveVariants: Int,
    val latestTransactions: List<LatestTransaction>
)