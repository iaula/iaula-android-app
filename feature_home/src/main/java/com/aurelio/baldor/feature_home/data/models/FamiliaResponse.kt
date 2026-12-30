package com.aurelio.baldor.feature_home.data.models

import com.google.gson.annotations.SerializedName

data class FamiliaResponse(
    @SerializedName("familia_id") val idFamilia: String,
    @SerializedName("familia_nombre") val nombre: String,
    val estado: String?,
    val hijos: List<FamiliaHijoResponse>
)
