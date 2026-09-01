package com.aurelio.baldor.feature_home.domain.usecases

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.feature_home.domain.contracts.EstudianteContract
import com.aurelio.baldor.feature_home.domain.entities.AsistenciaEntity

class AsistenciaUseCase(private val contract: EstudianteContract) {
    suspend operator fun invoke(
        dateIni: String,
        dateFin: String,
        codigo: String
    ): NetworkResult<List<AsistenciaEntity>> {
        return contract.getAsistenciaEstudiante(
            dateIni = dateIni,
            dateFin = dateFin,
            codigo = codigo
        )
    }
}
