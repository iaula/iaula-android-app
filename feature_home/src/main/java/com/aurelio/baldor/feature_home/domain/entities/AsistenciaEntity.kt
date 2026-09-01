package com.aurelio.baldor.feature_home.domain.entities

data class AsistenciaEntity (
    val matriz: Int,
    val entidad: String,
    val codigo: String,
    val fecha: String,
    val horing: String,
    val horsal: String,
    val estado: String,
    val estadoDes: String,
    val comentario: String,
    val justificacion: String
)