package com.aurelio.baldor.feature_home.data.models

data class FamiliaResponse(
    val id_familia: String,
    val nombre: String,
    val estado: String,
    val hijos: List<FamiliaHijoResponse>
)
