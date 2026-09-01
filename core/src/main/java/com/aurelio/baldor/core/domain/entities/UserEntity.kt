package com.aurelio.baldor.core.domain.entities

data class UserEntity (
    val usuario: String,
    val username: String,
    val codigo: String,
    val role: Int,
    val roleDes: String,
    val entidad: String,
    val estado: String,
    val dateReg: String
)