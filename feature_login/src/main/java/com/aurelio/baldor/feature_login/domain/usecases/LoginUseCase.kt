package com.aurelio.baldor.feature_login.domain.usecases

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.core.data.models.AuthResponse
import com.aurelio.baldor.feature_login.domain.contracts.AuthContract

class LoginUseCase(private val contract: AuthContract) {
    suspend operator fun invoke(username: String, password: String): NetworkResult<AuthResponse> {
        return contract.login(username, password)
    }
}