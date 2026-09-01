package com.aurelio.baldor.feature_login.domain.usecases

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.feature_login.domain.entities.InstitutionEntity
import com.aurelio.baldor.feature_login.domain.contracts.AuthContract

class InstitutionsUseCase (private val contract: AuthContract) {
    suspend operator fun invoke() : NetworkResult<List<InstitutionEntity>> = contract.getInstitutions()
}