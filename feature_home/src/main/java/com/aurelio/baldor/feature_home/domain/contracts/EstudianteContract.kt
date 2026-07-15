package com.aurelio.baldor.feature_home.domain.contracts

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.feature_home.data.models.AsistenciaResponse

interface EstudianteContract {
    suspend fun getAsistenciaEstudiante( date_ini: String, date_fin: String, codigo: String): NetworkResult<List<AsistenciaResponse>>
}