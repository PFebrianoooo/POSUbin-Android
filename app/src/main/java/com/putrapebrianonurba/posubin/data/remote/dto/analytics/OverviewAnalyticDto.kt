package com.putrapebrianonurba.posubin.data.remote.dto.analytics

import com.google.gson.annotations.SerializedName

data class OverviewAnalyticDto (
    @SerializedName("total_revenue")
    val totalRevenue: Int,
    @SerializedName("total_completed_transactions")
    val totalCompletedTransactions: Int,
    @SerializedName("total_products_sold")
    val totalProductsSold: Int,
    @SerializedName("best_selling_product")
    val bestSellingProduct: String,
    @SerializedName("average_revenue_per_transaction")
    val averageRevenuePerTransaction: Int,
    @SerializedName("average_qty_per_transaction")
    val averageQtyPerTransaction: Double,
    @SerializedName("total_unique_customers")
    val totalUniqueCustomers: Int,
    @SerializedName("popular_payment_method")
    val popularPaymentMethod: String,
    @SerializedName("total_active_variants")
    val totalActiveVariants: Int,
    @SerializedName("latest_transactions")
    val latestTransactions: List<LatestTransactionDto>
)