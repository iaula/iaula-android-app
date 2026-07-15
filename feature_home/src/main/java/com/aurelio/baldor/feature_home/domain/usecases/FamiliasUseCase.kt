package com.aurelio.baldor.feature_home.domain.usecases

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.feature_home.data.models.FamiliaResponse
import com.aurelio.baldor.feature_home.domain.contracts.FamiliaContract

class FamiliasUseCase (private val contract: FamiliaContract) {
    suspend operator fun invoke(codigo: String): NetworkResult<List<FamiliaResponse>> {
        return contract.getFamilias(codigo)
    }
}
