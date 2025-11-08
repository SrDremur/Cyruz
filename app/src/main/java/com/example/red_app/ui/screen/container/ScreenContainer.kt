package com.example.red_app.ui.screen.container

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.red_app.ui.screen.login.LoginScreen
import com.example.red_app.ui.screen.main.MainScreen
import com.example.red_app.ui.screen.register.RegisterScreen
import com.example.red_app.ui.screen.welcome.WelcomeScreen

@Composable
fun ScreenContainer() {
    // 1. Crear y recordar el NavController
    val navHostController = rememberNavController()

    // 2. Definir el NavHost
    NavHost(
        navController = navHostController,
        startDestination = NavGraph.Welcome.route // La pantalla de bienvenida es el inicio
    ) {
        // --- DESTINO: WELCOME ---
        composable(NavGraph.Welcome.route) {
            WelcomeScreen(
                onOpenLoginClicked = {
                    // Navega a la pantalla de Login
                    navHostController.navigate(NavGraph.Login.route)
                }
            )
        }

        // --- DESTINO: LOGIN ---
        composable(NavGraph.Login.route) {
            LoginScreen(
                onOpenMainClicked = {
                    // Navega a la pantalla principal
                    navHostController.navigate(NavGraph.Main.route)
                },
                onOpenRegisterClicked = {
                    // Navega a la pantalla de Registro
                    navHostController.navigate(NavGraph.Register.route)
                }
            )
        }

        // --- DESTINO: REGISTER ---
        composable(NavGraph.Register.route) {
            RegisterScreen(
                onOpenMainClicked = {
                    // Navega a la pantalla principal
                    navHostController.navigate(NavGraph.Main.route)
                },
                onOpenLoginClicked = {
                    // Navega a la pantalla de Login (para volver)
                    navHostController.navigate(NavGraph.Login.route)
                }
            )
        }

        // --- DESTINO: MAIN SCREEN ---
        composable(NavGraph.Main.route) {
            MainScreen()
        }

    }
}