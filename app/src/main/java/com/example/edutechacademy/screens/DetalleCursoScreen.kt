package com.example.edutechacademy.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun DetalleCursoScreen(navController: NavController, cursoId: Int) {
    Text("Detalle del curso $cursoId - próximamente")
}