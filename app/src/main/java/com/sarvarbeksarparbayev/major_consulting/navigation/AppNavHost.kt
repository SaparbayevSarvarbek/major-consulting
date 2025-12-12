package com.sarvarbeksarparbayev.major_consulting.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sarvarbeksarparbayev.major_consulting.ui.LoginScreen
import com.sarvarbeksarparbayev.major_consulting.ui.SplashScreen

object Routes {
    const val SPLASH = "splash"
    const val LOGIN = "login"
}
@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(navController)
        }
        composable(Routes.LOGIN) {
            LoginScreen()
        }
    }
}