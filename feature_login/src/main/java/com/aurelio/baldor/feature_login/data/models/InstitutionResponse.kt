package com.aurelio.baldor.feature_login.data.models

import com.google.gson.annotations.SerializedName

data class InstitutionResponse(
    val codigo: String,
    val nombre: String,
    @SerializedName("api_url") val apiUrl: String,
    @SerializedName("api_prefix") val apiPrefix: String,
    @SerializedName("logo_url") val logoUrl: String
)
