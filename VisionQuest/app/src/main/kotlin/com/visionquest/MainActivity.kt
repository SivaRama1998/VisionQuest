package com.visionquest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.visionquest.presentation.screens.login.LoginScreen
import com.visionquest.presentation.screens.home.HomeScreen
import com.visionquest.presentation.screens.splash.SplashScreen
import com.visionquest.presentation.theme.VisionQuestTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main Activity - Entry point of the application
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            VisionQuestTheme {
                VisionQuestApp()
            }
        }
    }
}

@Composable
fun VisionQuestApp() {
    val navController = rememberNavController()
    var showSplash by remember { mutableStateOf(true) }
    
    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            SplashScreen(
                onSplashComplete = {
                    showSplash = false
                    navController.navigate("login") {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            )
        }
        
        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        
        composable("home") {
            HomeScreen(
                onNavigateToGame = { gameType ->
                    navController.navigate("game/$gameType")
                },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }
        
        composable("game/{gameType}") { backStackEntry ->
            val gameType = backStackEntry.arguments?.getString("gameType") ?: "COLOR_DIFFERENCE"
            GamePlayScreen(
                gameType = gameType,
                onGameComplete = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Composable
fun GamePlayScreen(gameType: String, onGameComplete: () -> Unit) {
    // Placeholder - will be expanded
}
