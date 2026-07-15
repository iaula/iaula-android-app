package com.aurelio.baldor.core.domain.usecases

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.core.domain.contracts.CoreContract

class LogoutUseCase(private val contract: CoreContract) {
    suspend operator fun invoke(): NetworkResult<String> {
        return contract.logout()
    }
}