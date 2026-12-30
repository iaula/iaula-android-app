package com.aurelio.baldor.feature_login

import com.aurelio.baldor.feature_login.data.repositories.AuthRepository
import com.aurelio.baldor.feature_login.data.services.AuthApiService
import com.aurelio.baldor.feature_login.domain.contracts.AuthContract
import com.aurelio.baldor.feature_login.domain.usecases.InstitutionsUseCase
import com.aurelio.baldor.feature_login.domain.usecases.LoginUseCase
import com.aurelio.baldor.feature_login.presentation.screens.login.LoginViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module
import retrofit2.Retrofit

val loginModule = module {

    single<AuthApiService> { get<Retrofit>(named("authRetrofit")).create(AuthApiService::class.java) }

    single<AuthContract> { AuthRepository(get(), get()) }

    factory { LoginUseCase(get()) }
    factory { InstitutionsUseCase(get()) }

    viewModel { LoginViewModel(get(), get(), get(), get()) }
}
