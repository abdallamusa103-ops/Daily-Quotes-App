package com.abdallamusa.dailyquotes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.abdallamusa.dailyquotes.data.local.SettingsManager
import com.abdallamusa.dailyquotes.data.local.TokenManager
import com.abdallamusa.dailyquotes.ui.navigation.DailyQuotesNavGraph
import com.abdallamusa.dailyquotes.ui.navigation.Screen
import com.abdallamusa.dailyquotes.ui.theme.DailyQuotesTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var tokenManager: TokenManager

    @Inject
    lateinit var settingsManager: SettingsManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val isDarkMode by settingsManager.isDarkMode.collectAsState(initial = false)
            val navController = rememberNavController()
            
            // Check if user is logged in
            val startDestination = if (tokenManager.getToken() != null) {
                Screen.Quotes.route
            } else {
                Screen.Login.route
            }

            DailyQuotesTheme(darkTheme = isDarkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    DailyQuotesNavGraph(
                        navController = navController,
                        startDestination = startDestination
                    )
                }
            }
        }
    }
}