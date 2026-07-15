package com.aurelio.baldor.feature_home.data.models

data class AsistenciaResponse(
    val matriz: Int,
    val entidad: String,
    val codigo: String,
    val fecha: String,
    val horing: String?,
    val horsal: String?,
    val estado: String?,
    val estado_des: String?,
    val comentario: String?,
    val justificacion: String?
)
