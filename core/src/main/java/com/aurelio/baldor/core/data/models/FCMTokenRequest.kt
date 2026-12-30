package com.aurelio.baldor.core.data.models

import com.google.gson.annotations.SerializedName

data class FCMTokenRequest(
    @SerializedName("codigo_familia") val codigoFamilia: String,
    @SerializedName("institucion_codigo") val institucionCodigo: String,
    @SerializedName("fcm_token") val fcmToken: String,
    @SerializedName("dispositivo") val dispositivo: String = "android"
)
