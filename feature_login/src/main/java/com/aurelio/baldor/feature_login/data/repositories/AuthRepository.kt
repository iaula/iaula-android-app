package com.aurelio.baldor.feature_login.data.repositories

import com.aurelio.baldor.core.common.preferences.AuthPreferences
import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.core.common.result.safeApiCall
import com.aurelio.baldor.core.data.mappers.toDomain
import com.aurelio.baldor.core.domain.entities.UserEntity
import com.aurelio.baldor.feature_login.data.mappers.toDomain
import com.aurelio.baldor.feature_login.data.models.LoginRequest
import com.aurelio.baldor.feature_login.data.services.AuthApiService
import com.aurelio.baldor.feature_login.domain.contracts.AuthContract
import com.aurelio.baldor.feature_login.domain.entities.InstitutionEntity
import com.google.gson.Gson

class AuthRepository(
    private val api: AuthApiService,
    private val prefs: AuthPreferences
) : AuthContract {

    override suspend fun getInstitutions(): NetworkResult<List<InstitutionEntity>> {
        val result = safeApiCall { api.getInstitutions() }
        return when (result) {
            is NetworkResult.Success -> {
                NetworkResult.Success(result.data.map { it.toDomain() })
            }
            is NetworkResult.Error -> result
            NetworkResult.NoInternet -> NetworkResult.NoInternet
        }
    }

    override suspend fun login(usuario: String, password: String): NetworkResult<UserEntity> {
        val result = safeApiCall { api.login(LoginRequest(usuario, password)) }
        return when (result) {
            is NetworkResult.Success -> {
                prefs.saveTokens(result.data.accessToken)
                prefs.saveRefreshToken(result.data.refreshToken)
                prefs.saveUserData(Gson().toJson(result.data.userData))
                NetworkResult.Success(result.data.userData.toDomain())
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