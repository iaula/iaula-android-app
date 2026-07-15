package com.aurelio.baldor.feature_login.domain.usecases

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.feature_login.data.models.InstitutionResponse
import com.aurelio.baldor.feature_login.domain.contracts.AuthContract

class InstitutionsUseCase (private val contract: AuthContract) {
    suspend operator fun invoke() : NetworkResult<List<InstitutionResponse>> = contract.getInstitutions()
}