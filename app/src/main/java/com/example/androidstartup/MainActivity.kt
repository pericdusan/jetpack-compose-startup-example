package com.example.androidstartup

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.androidstartup.data.PreferencesManager
import com.example.androidstartup.presentation.Screen
import com.example.androidstartup.presentation.progressScreen.ProgressScreen
import com.example.androidstartup.ui.theme.AndroidStartupTheme
import dagger.hilt.android.AndroidEntryPoint
import java.util.*
import javax.inject.Inject

@Suppress("DEPRECATION")
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var app: App
    private var preferencesManager: PreferencesManager? = null
    private var navController: NavHostController? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setLanguage()
        preferencesManager = PreferencesManager(this)
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)
        setContent {
            AndroidStartupTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    navController = rememberNavController()
                    NavHost(
                        navController = navController!!,
                        startDestination = Screen.ProgressScreen.route,
                    ) {
                        composable(
                            route = Screen.ProgressScreen.route,
                        ) {
                            ProgressScreen()
                        }
                        composable(
                            route = Screen.LoginScreen.route,
                        ) {
                        }
                        composable(
                            route = Screen.RegistrationScreen.route,
                        ) {
                        }
                        composable(
                            route = Screen.SplashScreen.route,
                        ) {
                        }
                        composable(
                            route = Screen.MainScreen.route,
                        ) {
                        }
                        composable(
                            route = Screen.ResetPasswordScreen.route,
                        ) {
                        }
                    }
                }
            }
        }
    }

    private fun setLanguage() {
        val language = Locale.getDefault().language
        val config = resources.configuration
        val locale = Locale(language)
        config.setLocale(locale)
        resources.updateConfiguration(config, resources.displayMetrics)
    }
}
