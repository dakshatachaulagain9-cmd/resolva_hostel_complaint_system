package com.example.resolva.view

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val nav = rememberNavController()

    fun logout() {
        nav.navigate("landing") { popUpTo(0) }
    }

    NavHost(navController = nav, startDestination = "landing") {

        // Public pages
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

        // Hosteller pages
        composable("home") {
            HostellerDashboardScreen(
                onReport = { nav.navigate("report") },
                onMyComplaints = { nav.navigate("myComplaints") },
                onProfile = { nav.navigate("profile") },
                onLogout = { logout() }
            )
        }
        composable("report") {
            ReportProblemScreen(
                onSubmit = { nav.popBackStack() },
                onBack = { nav.popBackStack() }
            )
        }
        composable("myComplaints") {
            MyComplaintsScreen(
                onBack = { nav.popBackStack() },
                onReport = { nav.navigate("report") }
            )
        }
        composable("profile") {
            ProfileScreen(
                onDashboard = { nav.popBackStack("home", false) },
                onMyComplaints = { nav.navigate("myComplaints") },
                onLogout = { logout() }
            )
        }

        // Admin pages
        composable("admin") {
            AdminDashboardScreen(
                onAllComplaints = { nav.navigate("adminComplaints") },
                onLogout = { logout() }
            )
        }
        composable("adminComplaints") {
            AdminComplaintsScreen(
                onBack = { nav.popBackStack() },
                onLogout = { logout() }
            )
        }
    }
}