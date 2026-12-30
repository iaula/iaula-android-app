package com.aurelio.baldor.core.data.repositories

import com.aurelio.baldor.core.common.preferences.AuthPreferences
import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.core.common.result.safeApiCall
import com.aurelio.baldor.core.data.models.FCMTokenRequest
import com.aurelio.baldor.core.data.services.CoreApiService
import com.aurelio.baldor.core.domain.contracts.CoreContract

class CoreRepository (
    private val api: CoreApiService,
    private val prefs: AuthPreferences
) : CoreContract {
    override suspend fun logout(): NetworkResult<String> {
        val result = safeApiCall { api.logout() }
        return when (result) {
            is NetworkResult.Success -> {
                prefs.clear()
                NetworkResult.Success(result.data)
            }

            is NetworkResult.Error -> result
            NetworkResult.NoInternet -> NetworkResult.NoInternet
        }
    }

    override suspend fun registerFCMToken(request: FCMTokenRequest): NetworkResult<String> {
        return safeApiCall { api.registerFCMToken(request) }
    }
}