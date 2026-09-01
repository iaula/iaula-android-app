package com.aurelio.baldor.feature_login.presentation.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurelio.baldor.core.common.preferences.AuthPreferences
import com.aurelio.baldor.core.common.result.NetworkResult
import com.aurelio.baldor.feature_login.data.models.InstitutionResponse
import com.aurelio.baldor.feature_login.domain.entities.InstitutionEntity
import com.aurelio.baldor.feature_login.domain.usecases.InstitutionsUseCase
import com.aurelio.baldor.feature_login.domain.usecases.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val loginUseCase: LoginUseCase,
    private val institutionUseCase: InstitutionsUseCase,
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

        viewModelScope.launch {
            _uiState.update { it.copy(result = LoginResult.Loading) }

            when (val result = loginUseCase(usuario, password)) {
                is NetworkResult.Success -> {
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
}
