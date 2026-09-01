package com.aurelio.baldor.feature_login.data.mappers

import com.aurelio.baldor.feature_login.data.models.InstitutionResponse
import com.aurelio.baldor.feature_login.domain.entities.InstitutionEntity

fun InstitutionResponse.toDomain(): InstitutionEntity {
    return InstitutionEntity(
        codigo = codigo,
        nombre = nombre,
        apiUrl = apiUrl,
        apiPrefix = apiPrefix,
        logoUrl = logoUrl
    )
}