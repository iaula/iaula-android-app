package com.aurelio.baldor.app

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.aurelio.baldor.app.navigation.AppNavigation
import com.aurelio.baldor.app.ui.theme.AurelioBaldorAppTheme
import com.aurelio.baldor.core.common.preferences.AuthPreferences

class MainActivity : ComponentActivity() {
    private lateinit var authPreferences: AuthPreferences
    private var targetRoute by mutableStateOf<String?>(value = null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        authPreferences = AuthPreferences(this)
        enableEdgeToEdge()
        handleNotificationIntent(intent)
        setContent {
            AurelioBaldorAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        AppNavigation(
                            targetRoute = targetRoute
                        )
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleNotificationIntent(intent)
    }

    private fun handleNotificationIntent(intent: Intent?) {
        val route = intent?.getStringExtra("route")
        if (!route.isNullOrEmpty()) {
            targetRoute = route
        }
    }
}
