package com.aurelio.baldor.feature_home.data.mappers

import com.aurelio.baldor.feature_home.data.models.AsistenciaResponse
import com.aurelio.baldor.feature_home.domain.entities.AsistenciaEntity

fun AsistenciaResponse.toDomain(): AsistenciaEntity{
    return AsistenciaEntity(
        matriz = matriz,
        entidad = entidad,
        codigo = codigo,
        fecha = fecha,
        horing = horing ?: "",
        horsal = horsal ?: "",
        estado = estado ?: "",
        estadoDes = estadoDes ?: "",
        comentario = comentario ?: "",
        justificacion = justificacion ?: ""
    )
}