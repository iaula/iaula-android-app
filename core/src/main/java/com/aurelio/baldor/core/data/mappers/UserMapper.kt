package com.aurelio.baldor.core.data.mappers

import com.aurelio.baldor.core.data.models.UserData
import com.aurelio.baldor.core.domain.entities.UserEntity

fun UserData.toDomain() : UserEntity {
    return UserEntity(
        usuario = usuario,
        username = username,
        codigo = codigo,
        role = role,
        roleDes = roleDes,
        entidad = entidad,
        estado = estado,
        dateReg = dateReg
    )
}