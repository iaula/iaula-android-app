package com.aurelio.baldor.feature_home.presentation.screens.home

import com.aurelio.baldor.core.domain.entities.UserEntity
import com.aurelio.baldor.feature_home.domain.entities.AsistenciaEntity
import com.aurelio.baldor.feature_home.domain.entities.FamiliaHijoEntity

data class HomeState(
    val userData : UserEntity? = null,
    val hijos: List<FamiliaHijoEntity> = emptyList(),
    val asistencia: AsistenciaEntity? = null
)
