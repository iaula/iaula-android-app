package com.aurelio.baldor.feature_home.domain.contracts

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.feature_home.domain.entities.FamiliaEntity

interface FamiliaContract {
    suspend fun getFamilias(codigo: String): NetworkResult<List<FamiliaEntity>>
}