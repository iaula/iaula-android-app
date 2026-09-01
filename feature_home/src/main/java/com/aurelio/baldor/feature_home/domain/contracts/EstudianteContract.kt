package com.aurelio.baldor.feature_home.domain.contracts

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.feature_home.domain.entities.AsistenciaEntity

interface EstudianteContract {
    suspend fun getAsistenciaEstudiante(dateIni: String, dateFin: String, codigo: String): NetworkResult<List<AsistenciaEntity>>
}