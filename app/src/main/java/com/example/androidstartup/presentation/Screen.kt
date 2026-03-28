package com.example.androidstartup.presentation

sealed class Screen(val route: String) {
    object LoginScreen : Screen("login_screen")

    object RegistrationScreen : Screen("registration_screen")

    object SplashScreen : Screen("splash_screen")

    object ProgressScreen : Screen("progress_screen")

    object MainScreen : Screen("main_screen")

    object ResetPasswordScreen : Screen("reset_password_screen")
}
