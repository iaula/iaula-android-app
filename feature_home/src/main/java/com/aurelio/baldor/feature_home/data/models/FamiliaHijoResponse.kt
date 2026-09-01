package com.aurelio.baldor.feature_home.data.models

import com.google.gson.annotations.SerializedName

data class FamiliaHijoResponse(
    @SerializedName("id_estudiante") val idEstudiante: String,
    @SerializedName("id_persona") val idPersona: Int,
    val nombres: String,
    val apellidos: String,
    val sexo: String,
    @SerializedName("estado_est") val estadoEst: String,
    @SerializedName("grado_actual") val gradoActual: String?,
    val foto: String?
)
