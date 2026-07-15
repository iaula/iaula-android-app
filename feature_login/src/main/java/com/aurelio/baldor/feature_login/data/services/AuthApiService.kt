package com.aurelio.baldor.feature_login.data.services

import com.aurelio.baldor.core.data.models.NetworkResponse
import com.aurelio.baldor.core.data.models.AuthResponse
import com.aurelio.baldor.feature_login.data.models.InstitutionResponse
import com.aurelio.baldor.feature_login.data.models.LoginRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

//data class VersionResponse(val version_code: Int, val force_update: Boolean)

interface AuthApiService {

    @GET("institucion")
    suspend fun getInstitutions(): NetworkResponse<List<InstitutionResponse>>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): NetworkResponse<AuthResponse>

//    @GET("auth/profile")
//    suspend fun getProfile(): NetworkResponse<UserData>
//
}
