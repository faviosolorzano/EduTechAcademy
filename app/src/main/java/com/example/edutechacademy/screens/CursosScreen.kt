package com.example.edutechacademy.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.edutechacademy.listaCursos

@Composable
fun CursosScreen(navController: NavController) {
    var categoriaSeleccionada by remember { mutableStateOf("Todos") }
    val categorias = listOf("Todos", "Programación", "Diseño", "Negocios")

    val cursosFiltrados = if (categoriaSeleccionada == "Todos") {
        listaCursos
    } else {
        listaCursos.filter { it.categoria == categoriaSeleccionada }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Cursos disponibles", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            categorias.forEach { categoria ->
                FilterChip(
                    selected = categoriaSeleccionada == categoria,
                    onClick = { categoriaSeleccionada = categoria },
                    label = { Text(categoria) }
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(cursosFiltrados) { curso ->
                Card(
                    onClick = { navController.navigate("detalle/${curso.id}") },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(curso.titulo, style = MaterialTheme.typography.titleMedium)
                        Text("Instructor: ${curso.instructor}")
                        Text("Nivel: ${curso.nivel}")
                        Text("Categoría: ${curso.categoria}")
                    }
                }
            }
        }
    }
}