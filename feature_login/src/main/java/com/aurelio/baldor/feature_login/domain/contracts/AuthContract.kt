package com.aurelio.baldor.feature_login.domain.contracts

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.core.data.models.AuthResponse
import com.aurelio.baldor.feature_login.data.models.InstitutionResponse

interface AuthContract {
    suspend fun login(usuario: String, password: String): NetworkResult<AuthResponse>
    suspend fun getInstitutions(): NetworkResult<List<InstitutionResponse>>
}