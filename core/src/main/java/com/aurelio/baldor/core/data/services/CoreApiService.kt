package com.aurelio.baldor.core.data.services

import com.aurelio.baldor.core.data.models.AuthResponse
import com.aurelio.baldor.core.data.models.RefreshRequest
import com.aurelio.baldor.core.data.models.FCMTokenRequest
import com.aurelio.baldor.core.data.models.NetworkResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface CoreApiService {
    @POST("auth/refresh")
    suspend fun refresh(@Body request: RefreshRequest): NetworkResponse<AuthResponse>

    @POST("auth/logout")
    suspend fun logout(): NetworkResponse<String>

    @POST("notificaciones/registrar-token")
    suspend fun registerFCMToken(@Body request: FCMTokenRequest): NetworkResponse<String>
}