package com.aurelio.baldor.feature_home.domain.usecases

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.feature_home.domain.contracts.FamiliaContract
import com.aurelio.baldor.feature_home.domain.entities.FamiliaEntity

class FamiliasUseCase (private val contract: FamiliaContract) {
    suspend operator fun invoke(codigo: String): NetworkResult<List<FamiliaEntity>> {
        return contract.getFamilias(codigo)
    }
}
