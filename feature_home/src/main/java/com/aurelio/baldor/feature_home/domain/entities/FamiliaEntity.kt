package com.aurelio.baldor.feature_home.domain.entities

data class FamiliaEntity(
    val idFamilia: String,
    val nombre: String,
    val estado: String,
    val hijos: List<FamiliaHijoEntity>
)