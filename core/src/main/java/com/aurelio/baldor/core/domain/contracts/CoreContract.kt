package com.aurelio.baldor.core.domain.contracts

import com.aurelio.baldor.core.common.result.NetworkResult

interface CoreContract {
    suspend fun logout(): NetworkResult<String>
}