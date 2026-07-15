package com.aurelio.baldor.feature_home.data.repositories

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.core.common.result.safeApiCall
import com.aurelio.baldor.feature_home.data.models.FamiliaResponse
import com.aurelio.baldor.feature_home.data.services.FamiliaApiService
import com.aurelio.baldor.feature_home.domain.contracts.FamiliaContract

class FamiliaRepository(
    private val api: FamiliaApiService,
) : FamiliaContract {
    override suspend fun getFamilias(codigo: String): NetworkResult<List<FamiliaResponse>> {
        val result = safeApiCall { api.getFamilias(codigo = codigo) }
        return when (result) {
            is NetworkResult.Success -> {
                NetworkResult.Success(result.data)
            }
            is NetworkResult.Error -> result
            NetworkResult.NoInternet -> NetworkResult.NoInternet

        }
    }
}