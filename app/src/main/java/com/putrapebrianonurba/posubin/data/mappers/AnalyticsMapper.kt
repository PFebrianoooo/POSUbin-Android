package com.putrapebrianonurba.posubin.data.mappers

import com.putrapebrianonurba.posubin.data.remote.dto.analytics.LatestTransactionDto
import com.putrapebrianonurba.posubin.data.remote.dto.analytics.OverviewAnalyticDto
import com.putrapebrianonurba.posubin.data.remote.dto.analytics.ProductPopularAnalyticDto
import com.putrapebrianonurba.posubin.data.remote.dto.analytics.ProductPopularItemAnalyticDto
import com.putrapebrianonurba.posubin.data.remote.dto.analytics.ProductPopularItemSkuAnalyticDto
import com.putrapebrianonurba.posubin.data.remote.dto.analytics.ProductSoldAnalyticDto
import com.putrapebrianonurba.posubin.data.remote.dto.analytics.RevenueAnalyticDto
import com.putrapebrianonurba.posubin.domain.model.analytics.LatestTransaction
import com.putrapebrianonurba.posubin.domain.model.analytics.OverviewAnalytic
import com.putrapebrianonurba.posubin.domain.model.analytics.ProductPopularAnalytic
import com.putrapebrianonurba.posubin.domain.model.analytics.ProductPopularItemAnalytic
import com.putrapebrianonurba.posubin.domain.model.analytics.ProductPopularItemSkuAnalytic
import com.putrapebrianonurba.posubin.domain.model.analytics.ProductSoldAnalytic
import com.putrapebrianonurba.posubin.domain.model.analytics.RevenueAnalytic

fun RevenueAnalyticDto.toDomain(): RevenueAnalytic {
    return RevenueAnalytic(
        date = date,
        revenue = revenue
    )
}

fun ProductSoldAnalyticDto.toDomain(): ProductSoldAnalytic {
    return ProductSoldAnalytic(
        date = date,
        itemsSold = itemsSold
    )
}

fun ProductPopularAnalyticDto.toDomain(): ProductPopularAnalytic {
    return ProductPopularAnalytic(
        date = date,
        products = products.map { it.toDomain() }
    )
}

fun OverviewAnalyticDto.toDomain(): OverviewAnalytic {
    return OverviewAnalytic(
        totalRevenue = totalRevenue,
        totalCompletedTransactions = totalCompletedTransactions,
        totalProductsSold = totalProductsSold,
        bestSellingProduct = bestSellingProduct,
        averageRevenuePerTransaction = averageRevenuePerTransaction,
        averageQtyPerTransaction = averageQtyPerTransaction,
        totalUniqueCustomers = totalUniqueCustomers,
        popularPaymentMethod = popularPaymentMethod,
        totalActiveVariants = totalActiveVariants,
        latestTransactions = latestTransactions.map { it.toDomain() }
    )
}

fun LatestTransactionDto.toDomain(): LatestTransaction {
    return LatestTransaction(
        id = id,
        customerName = customerName,
        total = total,
        paymentMethod = paymentMethod,
        createdAt =  createdAt
    )
}

private fun ProductPopularItemAnalyticDto.toDomain(): ProductPopularItemAnalytic {
    return ProductPopularItemAnalytic(
        productName = productName,
        items = items.map { it.toDomain() }
    )
}

private fun ProductPopularItemSkuAnalyticDto.toDomain(): ProductPopularItemSkuAnalytic {
    return ProductPopularItemSkuAnalytic(
        skuCode = skuCode,
        itemsSold = itemsSold
    )
}