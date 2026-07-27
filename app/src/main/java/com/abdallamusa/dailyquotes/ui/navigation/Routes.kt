package com.abdallamusa.dailyquotes.ui.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Quotes : Screen("quotes")
    object Settings : Screen("settings")
}
