package com.aurelio.baldor.feature_home.data.models

import com.google.gson.annotations.SerializedName

data class AsistenciaResponse(
    val matriz: Int,
    val entidad: String,
    val codigo: String,
    val fecha: String,
    val horing: String?,
    val horsal: String?,
    val estado: String?,
    @SerializedName("estado_des") val estadoDes: String?,
    val comentario: String?,
    val justificacion: String?
)
