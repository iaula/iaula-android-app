package com.aurelio.baldor.core.data.models

import com.google.gson.annotations.SerializedName

data class AuthResponse(
    @SerializedName("token_type") val tokenType: String,
    @SerializedName("refresh_token") val refreshToken: String,
    @SerializedName("access_token") val accessToken: String,
    @SerializedName("user_data") val userData: UserData
)