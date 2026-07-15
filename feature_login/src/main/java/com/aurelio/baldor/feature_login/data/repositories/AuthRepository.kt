package com.aurelio.baldor.feature_login.data.repositories

import com.aurelio.baldor.core.common.preferences.AuthPreferences
import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.core.common.result.safeApiCall
import com.aurelio.baldor.core.data.models.AuthResponse
import com.aurelio.baldor.feature_login.data.models.InstitutionResponse
import com.aurelio.baldor.feature_login.data.models.LoginRequest
import com.aurelio.baldor.feature_login.data.services.AuthApiService
import com.aurelio.baldor.feature_login.domain.contracts.AuthContract
import com.google.gson.Gson

class AuthRepository(
    private val api: AuthApiService,
    private val prefs: AuthPreferences
) : AuthContract {

    override suspend fun getInstitutions(): NetworkResult<List<InstitutionResponse>> {
        val result = safeApiCall { api.getInstitutions() }
        return when (result) {
            is NetworkResult.Success -> {
                NetworkResult.Success(result.data)
            }
            is NetworkResult.Error -> result
            NetworkResult.NoInternet -> NetworkResult.NoInternet
        }
    }

    override suspend fun login(usuario: String, password: String): NetworkResult<AuthResponse> {
        val result = safeApiCall { api.login(LoginRequest(usuario, password)) }
        return when (result) {
            is NetworkResult.Success -> {
                prefs.saveTokens(result.data.access_token)
                prefs.saveRefreshToken(result.data.refresh_token)
                prefs.saveUserData(Gson().toJson(result.data.user_data))
                NetworkResult.Success(result.data)
            }

            is NetworkResult.Error -> result
            NetworkResult.NoInternet -> NetworkResult.NoInternet
        }
    }

//    suspend fun getProfile(): NetworkResult<UserData> =
//        safeApiCall { api.getProfile() }
//
//

}