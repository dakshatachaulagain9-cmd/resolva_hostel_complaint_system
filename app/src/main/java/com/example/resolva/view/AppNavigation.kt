package com.example.resolva.view

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val nav = rememberNavController()

    fun logout() = nav.navigate("landing") { popUpTo(0) }

    NavHost(navController = nav, startDestination = "landing") {
        composable("landing") {
            HomeScreen(
                onLogin = { nav.navigate("login") },
                onRegister = { nav.navigate("register") }
            )
        }
        composable("login") {
            LoginScreen(
                onLogin = { isAdmin ->
                    nav.navigate(if (isAdmin) "admin" else "home") { popUpTo("landing") }
                },
                onRegister = { nav.navigate("register") }
            )
        }
        composable("register") {
            RegisterScreen(
                onDone = { nav.navigate("home") { popUpTo("landing") } },
                onBack = { nav.popBackStack() }
            )
        }

}
}