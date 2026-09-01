package com.aurelio.baldor.core.data.models

import com.google.gson.annotations.SerializedName

data class UserData(
    val usuario: String,
    val username: String,
    val codigo: String,
    val role: Int,
    @SerializedName("role_des") val roleDes: String,
    val entidad: String,
    val estado: String,
    @SerializedName("date_reg") val dateReg: String
)