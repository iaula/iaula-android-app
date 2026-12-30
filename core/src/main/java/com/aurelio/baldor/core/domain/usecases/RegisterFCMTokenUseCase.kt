package com.aurelio.baldor.core.domain.usecases

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.core.data.models.FCMTokenRequest
import com.aurelio.baldor.core.domain.contracts.CoreContract

class RegisterFCMTokenUseCase(private val contract: CoreContract) {
    suspend operator fun invoke(request: FCMTokenRequest): NetworkResult<String> {
        return contract.registerFCMToken(request)
    }
}
