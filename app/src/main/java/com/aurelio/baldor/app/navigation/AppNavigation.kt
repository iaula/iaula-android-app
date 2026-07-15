package com.aurelio.baldor.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.aurelio.baldor.feature_home.presentation.screens.home.HomeScreen
import com.aurelio.baldor.feature_login.presentation.screens.login.LoginScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.SPLASH) {
        composable(Routes.SPLASH) {
            SplashScreen(navController = navController)
        }
        composable(Routes.LOGIN) {
            LoginScreen(
                navController = navController
            )
        }
        composable(Routes.HOME) {
            HomeScreen(navController = navController)
        }
        composable(Routes.NOTES) { /* Pantalla de Notas */ }
        composable(Routes.AGENDA) { /* Pantalla de Agenda */ }
    }
}
