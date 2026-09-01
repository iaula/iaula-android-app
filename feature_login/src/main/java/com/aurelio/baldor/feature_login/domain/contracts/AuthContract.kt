package com.aurelio.baldor.feature_login.domain.contracts

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.core.domain.entities.UserEntity
import com.aurelio.baldor.feature_login.domain.entities.InstitutionEntity

interface AuthContract {
    suspend fun login(usuario: String, password: String): NetworkResult<UserEntity>
    suspend fun getInstitutions(): NetworkResult<List<InstitutionEntity>>
}