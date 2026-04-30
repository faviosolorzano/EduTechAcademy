package com.example.edutechacademy.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.edutechacademy.listaCursos

@Composable
fun MisCursosScreen(navController: NavController, nombre: String) {
    val cursosInscritos = com.example.edutechacademy.cursosInscritos

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Cursos de $nombre", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(cursosInscritos) { curso ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(curso.titulo, style = MaterialTheme.typography.titleSmall)
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { 0.5f },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("50% completado")

                        Spacer(modifier = Modifier.height(8.dp))
                        Button(
                            onClick = {
                                com.example.edutechacademy.cursosInscritos.remove(curso)
                                navController.popBackStack()
                                navController.navigate("miscursos/$nombre")
                            }
                        ) {
                            Text("Eliminar")
                        }
                    }
                }
            }
        }
    }
}