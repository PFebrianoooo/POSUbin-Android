package com.putrapebrianonurba.posubin.di

import com.putrapebrianonurba.posubin.data.repository.AnalyticsRepositoryImpl
import com.putrapebrianonurba.posubin.data.repository.AuthRepositoryImpl
import com.putrapebrianonurba.posubin.data.repository.CartRepositoryImpl
import com.putrapebrianonurba.posubin.data.repository.InventoryRepositoryImpl
import com.putrapebrianonurba.posubin.data.repository.OrderRepositoryImpl
import com.putrapebrianonurba.posubin.data.repository.ProductRepositoryImpl
import com.putrapebrianonurba.posubin.data.repository.PurchaseOrderRepositoryImpl
import com.putrapebrianonurba.posubin.domain.repository.AnalyticsRepository
import com.putrapebrianonurba.posubin.domain.repository.AuthRepository
import com.putrapebrianonurba.posubin.domain.repository.CartRepository
import com.putrapebrianonurba.posubin.domain.repository.InventoryRepository
import com.putrapebrianonurba.posubin.domain.repository.OrderRepository
import com.putrapebrianonurba.posubin.domain.repository.ProductRepository
import com.putrapebrianonurba.posubin.domain.repository.PurchaseOrderRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    // BINDING AUTH REPOSITORY
    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindInventoryRepository(
        inventoryRepositoryImpl: InventoryRepositoryImpl
    ): InventoryRepository

    @Binds
    @Singleton
    abstract fun bindProductRepository(
        productRepositoryImpl: ProductRepositoryImpl
    ): ProductRepository

    @Binds
    @Singleton
    abstract fun bindCartRepository(
        cartRepositoryImpl: CartRepositoryImpl
    ): CartRepository

    @Binds
    @Singleton
    abstract fun bindPurchaseOrdersRepository(
        purchaseOrderRepositoryImpl: PurchaseOrderRepositoryImpl
    ): PurchaseOrderRepository

    @Binds
    @Singleton
    abstract fun bindOrderRepository(
        orderRepositoryImpl: OrderRepositoryImpl
    ): OrderRepository

    @Binds
    @Singleton
    abstract fun bindAnalyticsRepository(
        analyticsRepositoryImpl: AnalyticsRepositoryImpl
    ): AnalyticsRepository
}