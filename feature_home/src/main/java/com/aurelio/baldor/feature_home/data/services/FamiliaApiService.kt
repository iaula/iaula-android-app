package com.aurelio.baldor.feature_home.data.services

import com.aurelio.baldor.core.data.models.NetworkResponse
import com.aurelio.baldor.feature_home.data.models.FamiliaResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface  FamiliaApiService{
    @GET("academico/estudiante/familias")
    suspend fun getFamilias(@Query("codigo") codigo: String): NetworkResponse<List<FamiliaResponse>>
}
