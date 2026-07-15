package com.aurelio.baldor.feature_home.presentation.screens.home

import com.aurelio.baldor.feature_home.data.models.AsistenciaResponse
import com.aurelio.baldor.feature_home.data.models.FamiliaHijoResponse
import com.aurelio.baldor.core.data.models.UserData

data class HomeState(
    val userData : UserData? = null,
    val hijos: List<FamiliaHijoResponse> = emptyList(),
    val asistencia: AsistenciaResponse? = null
)
