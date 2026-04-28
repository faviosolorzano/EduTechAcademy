package com.example.edutechacademy.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.edutechacademy.screens.LoginScreen
import com.example.edutechacademy.screens.HomeScreen
import com.example.edutechacademy.screens.CursosScreen
import com.example.edutechacademy.screens.DetalleCursoScreen
import com.example.edutechacademy.screens.PerfilScreen
import com.example.edutechacademy.screens.RegistroScreen

@Composable
fun NavegacionApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(navController)
        }
        composable("home") {
            HomeScreen(navController)
        }
        composable("cursos") {
            CursosScreen(navController)
        }
        composable("detalle/{cursoId}",
            arguments = listOf(navArgument("cursoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("cursoId") ?: 1
            DetalleCursoScreen(navController, id)
        }
        composable("perfil") {
            PerfilScreen(navController)
        }

        composable("registro") {
            RegistroScreen(navController)
        }
    }
}