package com.aurelio.baldor.feature_home.data.models

data class FamiliaHijoResponse(
    val id_estudiante: String,
    val id_persona: Int,
    val nombres: String,
    val apellidos: String,
    val sexo: String,
    val estado_est: String,
    val grado_actual: String?,
    val foto: String?
)
