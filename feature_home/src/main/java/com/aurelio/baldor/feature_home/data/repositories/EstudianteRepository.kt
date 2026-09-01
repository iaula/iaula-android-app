package com.aurelio.baldor.feature_home.data.repositories

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.core.common.result.safeApiCall
import com.aurelio.baldor.feature_home.data.mappers.toDomain
import com.aurelio.baldor.feature_home.data.models.AsistenciaResponse
import com.aurelio.baldor.feature_home.data.services.EstudianteApiService
import com.aurelio.baldor.feature_home.domain.contracts.EstudianteContract
import com.aurelio.baldor.feature_home.domain.entities.AsistenciaEntity

class EstudianteRepository(
    private val api: EstudianteApiService,
) : EstudianteContract{
    override suspend fun getAsistenciaEstudiante(
        dateIni: String,
        dateFin: String,
        codigo: String
    ): NetworkResult<List<AsistenciaEntity>> {

        val result = safeApiCall {
            api.getAsistenciaEstudiante(
                dateIni = dateIni,
                dateFin = dateFin,
                codigo = codigo
            )
        }
        return when (result) {
            is NetworkResult.Success -> {
                NetworkResult.Success(result.data.map { it.toDomain() })
            }

            is NetworkResult.Error -> result
            NetworkResult.NoInternet -> NetworkResult.NoInternet

        }
    }
}