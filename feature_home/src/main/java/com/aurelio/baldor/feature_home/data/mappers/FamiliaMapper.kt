package com.aurelio.baldor.feature_home.data.mappers

import com.aurelio.baldor.feature_home.data.models.FamiliaHijoResponse
import com.aurelio.baldor.feature_home.data.models.FamiliaResponse
import com.aurelio.baldor.feature_home.domain.entities.FamiliaEntity
import com.aurelio.baldor.feature_home.domain.entities.FamiliaHijoEntity

fun FamiliaResponse.toDomain() : FamiliaEntity{
    return FamiliaEntity(
        idFamilia = idFamilia,
        nombre = nombre,
        estado = estado ?: "-",
        hijos = hijos.map { it.toDomain() }
    )
}

fun FamiliaHijoResponse.toDomain() : FamiliaHijoEntity{
    return FamiliaHijoEntity(
        idEstudiante = idEstudiante,
        idPersona = idPersona,
        nombres = nombres,
        apellidos = apellidos,
        sexo = sexo,
        estadoEst = estadoEst,
        gradoActual = gradoActual ?: "-",
        foto = foto ?: ""
    )
}