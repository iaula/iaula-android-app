package com.aurelio.baldor.feature_login.presentation.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurelio.baldor.core.common.preferences.AuthPreferences
import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.core.data.models.FCMTokenRequest
import com.aurelio.baldor.core.domain.usecases.RegisterFCMTokenUseCase
import com.aurelio.baldor.feature_login.domain.entities.InstitutionEntity
import com.aurelio.baldor.feature_login.domain.usecases.InstitutionsUseCase
import com.aurelio.baldor.feature_login.domain.usecases.LoginUseCase
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class LoginViewModel(
    private val loginUseCase: LoginUseCase,
    private val institutionUseCase: InstitutionsUseCase,
    private val registerFCMTokenUseCase: RegisterFCMTokenUseCase,
    private val authPreferences: AuthPreferences
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginState())
    val uiState: StateFlow<LoginState> = _uiState

    init {
        loadInstitutions()
    }

    private fun loadInstitutions() {
        viewModelScope.launch {
            authPreferences.clear()
            _uiState.update { it.copy(isLoadingInstitutions = true) }
            when (val result = institutionUseCase()) {
                is NetworkResult.Success -> {
                    _uiState.update {
                        it.copy(
                            institutions = result.data,
                            isLoadingInstitutions = false
                        )
                    }
                }

                is NetworkResult.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoadingInstitutions = false
                        )
                    }
                }

                NetworkResult.NoInternet -> {
                    _uiState.update {
                        it.copy(
                            result = LoginResult.Error("Sin conexión a internet")
                        )
                    }
                }
            }
        }
    }

    fun onInstitutionSelected(institution: InstitutionEntity) {
        viewModelScope.launch {
            authPreferences.saveInstitutionConfig(
                institution.apiUrl,
                institution.apiPrefix
            )
            _uiState.update { it.copy(selectedInstitution = institution) }
        }
    }

    fun onUsuarioChanged(newUsuario: String) {
        _uiState.update { it.copy(usuario = newUsuario) }
    }

    fun onPasswordChanged(newPassword: String) {
        _uiState.update { it.copy(password = newPassword) }
    }

    fun login() {
        val usuario = _uiState.value.usuario
        val password = _uiState.value.password
        val selectedInstitution = _uiState.value.selectedInstitution

        if (selectedInstitution == null) {
            _uiState.update { it.copy(result = LoginResult.Error("Seleccione una institución")) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(result = LoginResult.Loading) }

            when (val result = loginUseCase(usuario, password)) {
                is NetworkResult.Success -> {
                    registerFCM(result.data.codigo, selectedInstitution.codigo)
                    _uiState.update {
                        it.copy(
                            result = LoginResult.Success(result.data)
                        )
                    }
                }

                is NetworkResult.Error -> {
                    _uiState.update {
                        it.copy(
                            result = LoginResult.Error(result.message)
                        )
                    }
                }

                NetworkResult.NoInternet -> {
                    _uiState.update {
                        it.copy(
                            result = LoginResult.Error("Sin conexión a internet")
                        )
                    }
                }
            }
        }
    }

    private fun registerFCM(codigoFamilia: String, institucionCodigo: String) {
        viewModelScope.launch {
            try {
                val token = FirebaseMessaging.getInstance().token.await()
                registerFCMTokenUseCase(
                    FCMTokenRequest(
                        codigoFamilia = codigoFamilia,
                        institucionCodigo = institucionCodigo,
                        fcmToken = token
                    )
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
