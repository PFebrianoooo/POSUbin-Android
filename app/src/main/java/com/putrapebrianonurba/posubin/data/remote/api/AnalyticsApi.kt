package com.putrapebrianonurba.posubin.data.remote.api

import com.putrapebrianonurba.posubin.data.remote.dto.analytics.OverviewAnalyticDto
import com.putrapebrianonurba.posubin.data.remote.dto.analytics.ProductPopularAnalyticDto
import com.putrapebrianonurba.posubin.data.remote.dto.analytics.ProductSoldAnalyticDto
import com.putrapebrianonurba.posubin.data.remote.dto.analytics.RevenueAnalyticDto
import okhttp3.ResponseBody
import retrofit2.http.GET
import retrofit2.http.Query

interface AnalyticsApi {
    @GET("analytics/overview")
    suspend fun getAnalyticsOverview(): OverviewAnalyticDto

    @GET("analytics/revenue")
    suspend fun getRevenueAnalytics(): List<RevenueAnalyticDto>

    @GET("analytics/items-sold")
    suspend fun getProductSoldAnalytics(): List<ProductSoldAnalyticDto>

    @GET("analytics/popular-items")
    suspend fun getProductPopularAnalytics(): List<ProductPopularAnalyticDto>

    @GET("analytics/sales-report/download")
    suspend fun downloadSalesReport(
        @Query("startDate") startDate: String,
        @Query("endDate") endDate: String
    ): ResponseBody
}