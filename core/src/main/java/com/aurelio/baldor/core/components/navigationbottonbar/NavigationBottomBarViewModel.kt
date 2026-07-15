package com.aurelio.baldor.core.components.navigationbottonbar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurelio.baldor.core.domain.usecases.LogoutUseCase
import kotlinx.coroutines.launch

class NavigationBottomBarViewModel(
private val logoutUseCase: LogoutUseCase
) : ViewModel() {
    fun logout() {
        viewModelScope.launch {
            logoutUseCase()
        }
    }
}
