package com.aurelio.baldor.feature_home.domain.entities

data class FamiliaHijoEntity(
    val idEstudiante: String,
    val idPersona: Int,
    val nombres: String,
    val apellidos: String,
    val sexo: String,
    val estadoEst: String,
    val gradoActual: String,
    val foto: String
)