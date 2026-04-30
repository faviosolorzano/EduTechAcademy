package com.example.edutechacademy.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.edutechacademy.listaCursos
import com.example.edutechacademy.cursosInscritos

@Composable
fun DetalleCursoScreen(navController: NavController, cursoId: Int) {
    val curso = listaCursos.find { it.id == cursoId }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        IconButton(onClick = { navController.popBackStack() }) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
        }

        if (curso != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(curso.titulo, style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Instructor: ${curso.instructor}")
            Spacer(modifier = Modifier.height(4.dp))
            Text("Nivel: ${curso.nivel}")
            Spacer(modifier = Modifier.height(4.dp))
            Text("Duración: ${curso.duracion}")
            Spacer(modifier = Modifier.height(4.dp))
            Text("Categoría: ${curso.categoria}")
            Spacer(modifier = Modifier.height(16.dp))
            Text(curso.descripcion, style = MaterialTheme.typography.bodyLarge)

            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    if (!cursosInscritos.contains(curso)) {
                        cursosInscritos.add(curso)
                    }
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Inscribirse")
            }

        }
    }
}