package com.putrapebrianonurba.posubin.domain.repository

import android.content.Context
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.model.analytics.OverviewAnalytic
import com.putrapebrianonurba.posubin.domain.model.analytics.ProductPopularAnalytic
import com.putrapebrianonurba.posubin.domain.model.analytics.ProductSoldAnalytic
import com.putrapebrianonurba.posubin.domain.model.analytics.RevenueAnalytic
import kotlinx.coroutines.flow.Flow
import java.io.File

interface AnalyticsRepository {
    suspend fun getAnalyticOverview(): Flow<Resource<OverviewAnalytic>>
    suspend fun getRevenueAnalytic(): Flow<Resource<List<RevenueAnalytic>>>
    suspend fun getProductSoldAnalytic(): Flow<Resource<List<ProductSoldAnalytic>>>
    suspend fun getProductPopularAnalytics(): Flow<Resource<List<ProductPopularAnalytic>>>
    suspend fun downloadSalesReport(startDate: String, endDate: String, context: Context): Flow<Resource<File>>
}