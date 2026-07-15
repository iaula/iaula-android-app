package com.aurelio.baldor.feature_home

import com.aurelio.baldor.feature_home.data.repositories.EstudianteRepository
import com.aurelio.baldor.feature_home.data.repositories.FamiliaRepository
import com.aurelio.baldor.feature_home.data.services.EstudianteApiService
import com.aurelio.baldor.feature_home.data.services.FamiliaApiService
import com.aurelio.baldor.feature_home.domain.contracts.EstudianteContract
import com.aurelio.baldor.feature_home.domain.contracts.FamiliaContract
import com.aurelio.baldor.feature_home.domain.usecases.AsistenciaUseCase
import com.aurelio.baldor.feature_home.domain.usecases.FamiliasUseCase
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import com.aurelio.baldor.feature_home.presentation.screens.home.HomeViewModel
import org.koin.core.qualifier.named
import retrofit2.Retrofit

val homeModule = module {

    single<FamiliaApiService> { get<Retrofit>(named("mainRetrofit")).create(FamiliaApiService::class.java) }
    single<EstudianteApiService> { get<Retrofit>(named("mainRetrofit")).create(EstudianteApiService::class.java) }

    single<FamiliaContract> { FamiliaRepository(get()) }
    single<EstudianteContract> { EstudianteRepository(get()) }

    factory { FamiliasUseCase(get()) }
    factory { AsistenciaUseCase(get()) }

    viewModel { HomeViewModel(get(), get(), get()) }
}