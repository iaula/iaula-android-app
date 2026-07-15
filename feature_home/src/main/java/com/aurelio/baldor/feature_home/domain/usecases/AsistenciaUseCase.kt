package com.aurelio.baldor.feature_home.domain.usecases

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.feature_home.data.models.AsistenciaResponse
import com.aurelio.baldor.feature_home.domain.contracts.EstudianteContract

class AsistenciaUseCase(private val contract: EstudianteContract) {
    suspend operator fun invoke(
        date_ini: String,
        date_fin: String,
        codigo: String
    ): NetworkResult<List<AsistenciaResponse>> {
        return contract.getAsistenciaEstudiante(
            date_ini = date_ini,
            date_fin = date_fin,
            codigo = codigo
        )
    }
}
