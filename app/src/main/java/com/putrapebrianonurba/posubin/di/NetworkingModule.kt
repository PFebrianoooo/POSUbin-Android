package com.putrapebrianonurba.posubin.di

import com.putrapebrianonurba.posubin.core.utils.network.AuthAuthenticator
import com.putrapebrianonurba.posubin.core.utils.network.AuthInterceptor
import com.putrapebrianonurba.posubin.data.remote.api.AnalyticsApi
import com.putrapebrianonurba.posubin.data.remote.api.AuthApi
import com.putrapebrianonurba.posubin.data.remote.api.CartApi
import com.putrapebrianonurba.posubin.data.remote.api.InventoryApi
import com.putrapebrianonurba.posubin.data.remote.api.OrderApi
import com.putrapebrianonurba.posubin.data.remote.api.ProductApi
import com.putrapebrianonurba.posubin.data.remote.api.PurchaseOrdersApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkingModule {
    // NETWORKING PROVIDERS
    @Provides
    @Singleton
    fun provideOkHttpClient(
        authInterceptor: AuthInterceptor,
        authAuthenticator: AuthAuthenticator
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .authenticator(authAuthenticator)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("http://10.0.2.2:3000/") // For Virtual Devices
            // .baseUrl("http://127.0.0.1:3000/") // For Hard Devices
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }

    // API PROVIDERS
    @Provides
    @Singleton
    fun provideAuthApiService(
        retrofit: Retrofit
    ): AuthApi {
        return retrofit.create(AuthApi::class.java)
    }

    @Provides
    @Singleton
    fun provideInventoryApi(
        retrofit: Retrofit
    ): InventoryApi {
        return retrofit.create(InventoryApi::class.java)
    }

    @Provides
    @Singleton
    fun provideProductApi(
        retrofit: Retrofit
    ): ProductApi {
        return retrofit.create(ProductApi::class.java)
    }

    @Provides
    @Singleton
    fun provideCartApi(
        retrofit: Retrofit
    ): CartApi {
        return retrofit.create(CartApi::class.java)
    }

    @Provides
    @Singleton
    fun providePurchaseOrdersApi(
        retrofit: Retrofit
    ): PurchaseOrdersApi {
        return retrofit.create(PurchaseOrdersApi::class.java)
    }

    @Provides
    @Singleton
    fun provideOrderApi(
        retrofit: Retrofit
    ): OrderApi {
        return retrofit.create(OrderApi::class.java)
    }

    @Provides
    @Singleton
    fun provideAnalyticsApi(
        retrofit: Retrofit
    ): AnalyticsApi {
        return retrofit.create(AnalyticsApi::class.java)
    }
}
