package com.aurelio.baldor.feature_home.data.repositories

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.core.common.result.safeApiCall
import com.aurelio.baldor.feature_home.data.models.AsistenciaResponse
import com.aurelio.baldor.feature_home.data.services.EstudianteApiService
import com.aurelio.baldor.feature_home.domain.contracts.EstudianteContract

class EstudianteRepository(
    private val api: EstudianteApiService,
) : EstudianteContract{
    override suspend fun getAsistenciaEstudiante(
        date_ini: String,
        date_fin: String,
        codigo: String
    ): NetworkResult<List<AsistenciaResponse>> {
        println("DEBUG_API: date_ini=$date_ini&date_fin=$date_fin&codigo=$codigo")

        val result = safeApiCall {
            api.getAsistenciaEstudiante(
                date_ini = date_ini,
                date_fin = date_fin,
                codigo = codigo
            )
        }
        return when (result) {
            is NetworkResult.Success -> {
                NetworkResult.Success(result.data)
            }

            is NetworkResult.Error -> result
            NetworkResult.NoInternet -> NetworkResult.NoInternet

        }
    }
}