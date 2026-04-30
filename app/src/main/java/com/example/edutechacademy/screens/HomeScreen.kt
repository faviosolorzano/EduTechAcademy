package com.example.edutechacademy.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController, nombre: String, correo: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        Text(text = "¡Bienvenido, $nombre!", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "¿Qué deseas hacer hoy?", style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = { navController.navigate("cursos") },
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text("Cursos")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("miscursos/$nombre") },
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text("Mis Cursos")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("perfil/$nombre/$correo") },
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text("Perfil")
        }
    }
}