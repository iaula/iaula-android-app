package com.aurelio.baldor.core

import com.aurelio.baldor.core.components.alertmessage.AlertMessageViewModel
import com.aurelio.baldor.core.components.navigationbottonbar.NavigationBottomBarViewModel
import com.aurelio.baldor.core.common.preferences.AuthPreferences
import com.aurelio.baldor.core.network.interceptors.AuthInterceptor
import com.aurelio.baldor.core.network.interceptors.DynamicUrlInterceptor
import com.aurelio.baldor.core.network.config.NetworkConfig
import com.aurelio.baldor.core.data.repositories.CoreRepository
import com.aurelio.baldor.core.domain.usecases.LogoutUseCase
import com.aurelio.baldor.core.domain.usecases.RegisterFCMTokenUseCase
import com.aurelio.baldor.core.data.services.CoreApiService
import com.aurelio.baldor.core.domain.contracts.CoreContract
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.qualifier.named
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import org.koin.dsl.module

val coreModule = module {
    single { AuthPreferences(get()) }

    single(named("baseClient")) {
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .addInterceptor(DynamicUrlInterceptor(get()))
            .build()
    }

    single(named("authClient")) {
        get<OkHttpClient>(named("baseClient")).newBuilder()
            .addInterceptor(AuthInterceptor(get(), get()))
            .build()
    }

    single(named("authRetrofit")) {
        Retrofit.Builder()
            .baseUrl(NetworkConfig.BASE_URL)
            .client(get(named("baseClient")))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single(named("mainRetrofit")) {
        Retrofit.Builder()
            .baseUrl(NetworkConfig.BASE_URL)
            .client(get(named("authClient")))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<CoreApiService> { get<Retrofit>(named("authRetrofit")).create(CoreApiService::class.java) }

    single<CoreContract> { CoreRepository(get(), get()) }

    factory { LogoutUseCase(get()) }
    factory { RegisterFCMTokenUseCase(get()) }

    viewModel { AlertMessageViewModel() }
    viewModel { NavigationBottomBarViewModel(get()) }
}
