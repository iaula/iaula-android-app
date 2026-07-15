package com.aurelio.baldor.feature_home.data.services

import com.aurelio.baldor.core.data.models.NetworkResponse
import com.aurelio.baldor.feature_home.data.models.AsistenciaResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface EstudianteApiService {
    @GET("academico/asistencia/estudiante")
    suspend fun getAsistenciaEstudiante(@Query("date_ini") date_ini: String, @Query("date_fin") date_fin: String, @Query("codigo") codigo: String): NetworkResponse<List<AsistenciaResponse>>
}
