package com.aurelio.baldor.feature_home.data.models

import com.google.gson.annotations.SerializedName

data class FamiliaResponse(
    @SerializedName("id_familia") val idFamilia: String,
    val nombre: String,
    val estado: String,
    val hijos: List<FamiliaHijoResponse>
)
