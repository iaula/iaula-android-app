package com.aurelio.baldor.feature_login.presentation.screens.login

import com.aurelio.baldor.core.data.models.AuthResponse
import com.aurelio.baldor.feature_login.data.models.InstitutionResponse

sealed class LoginResult {
    object Idle : LoginResult()
    object Loading : LoginResult()
    data class Success(val data: AuthResponse) : LoginResult()
    data class Error(val message: String) : LoginResult()
}

data class LoginState(
    val usuario: String = "",
    val password: String = "",
    val result: LoginResult = LoginResult.Idle,

    val institutions: List<InstitutionResponse> = emptyList(),
    val isLoadingInstitutions: Boolean = false,
    val selectedInstitution: InstitutionResponse? = null,
)
