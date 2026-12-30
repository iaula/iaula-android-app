package com.aurelio.baldor.core.domain.contracts

import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.core.data.models.FCMTokenRequest

interface CoreContract {
    suspend fun logout(): NetworkResult<String>
    suspend fun registerFCMToken(request: FCMTokenRequest): NetworkResult<String>
}