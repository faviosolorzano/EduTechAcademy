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
import com.example.edutechacademy.screens.MisCursosScreen


@Composable
fun NavegacionApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(navController)
        }
        composable("home/{nombre}/{correo}",
            arguments = listOf(
                navArgument("nombre") { type = NavType.StringType },
                navArgument("correo") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            val correo = backStackEntry.arguments?.getString("correo") ?: ""
            HomeScreen(navController, nombre, correo)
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
        composable("perfil/{nombre}/{correo}",
            arguments = listOf(
                navArgument("nombre") { type = NavType.StringType },
                navArgument("correo") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            val correo = backStackEntry.arguments?.getString("correo") ?: ""
            PerfilScreen(navController, nombre, correo)
        }

        composable("miscursos/{nombre}",
            arguments = listOf(navArgument("nombre") { type = NavType.StringType })
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            MisCursosScreen(navController, nombre)
        }


    }
}