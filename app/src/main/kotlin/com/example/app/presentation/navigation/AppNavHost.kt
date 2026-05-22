package com.example.app.presentation.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.app.presentation.feature.auth.forgot.ForgotPasswordScreen
import com.example.app.presentation.feature.auth.login.LoginScreen
import com.example.app.presentation.feature.auth.signup.SignUpScreen
import com.example.app.presentation.feature.home.HomeScreen
import com.example.app.presentation.feature.splash.SplashScreen

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
) {
    fun navigate(route: String, popUpToRoute: String? = null, inclusive: Boolean = false) {
        navController.navigate(route) {
            popUpToRoute?.let { popUpTo(it) { this.inclusive = inclusive } }
            launchSingleTop = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH,
        modifier = Modifier.fillMaxSize(),
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onNavigate = { route ->
                    navigate(route, popUpToRoute = Routes.SPLASH, inclusive = true)
                },
            )
        }
        composable(Routes.LOGIN) {
            LoginScreen(
                onNavigate = { route ->
                    val popUp = if (route == Routes.HOME) Routes.LOGIN else null
                    navigate(route, popUpToRoute = popUp, inclusive = route == Routes.HOME)
                },
            )
        }
        composable(Routes.SIGN_UP) {
            SignUpScreen(
                onNavigate = { route ->
                    when (route) {
                        Routes.HOME, Routes.LOGIN ->
                            navigate(route, popUpToRoute = Routes.SIGN_UP, inclusive = true)
                        else -> navigate(route)
                    }
                },
            )
        }
        composable(Routes.FORGOT_PASSWORD) {
            ForgotPasswordScreen(
                onNavigate = { route -> navigate(route) },
            )
        }
        composable(Routes.HOME) {
            HomeScreen(
                onSignOut = {
                    navigate(Routes.LOGIN, popUpToRoute = Routes.HOME, inclusive = true)
                },
            )
        }
    }
}
