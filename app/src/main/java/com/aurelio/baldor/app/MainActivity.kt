package com.aurelio.baldor.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.aurelio.baldor.app.navigation.AppNavigation
import com.aurelio.baldor.app.ui.theme.AurelioBaldorAppTheme
import com.aurelio.baldor.core.common.preferences.AuthPreferences

class MainActivity : ComponentActivity() {
    private lateinit var authPreferences: AuthPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        authPreferences = AuthPreferences(this)
        enableEdgeToEdge()
        setContent {
            AurelioBaldorAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    AppNavigation()
                }
            }
        }
    }
}
