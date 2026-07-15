package com.aurelio.baldor.core.data.models

data class AuthResponse(
    val token_type: String,
    val refresh_token: String,
    val access_token: String,
    val user_data: UserData
)