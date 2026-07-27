package com.abdallamusa.dailyquotes.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.abdallamusa.dailyquotes.ui.login.LoginScreen
import com.abdallamusa.dailyquotes.ui.quotes.QuotesScreen
import com.abdallamusa.dailyquotes.ui.settings.SettingsScreen

@Composable
fun DailyQuotesNavGraph(
    navController: NavHostController,
    startDestination: String
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToQuotes = {
                    navController.navigate(Screen.Quotes.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Quotes.route) {
            QuotesScreen(
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }
        
        composable(Screen.Settings.route) {
            SettingsScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Quotes.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
