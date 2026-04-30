package com.example.edutechacademy.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.edutechacademy.listaCursos

@Composable
fun PerfilScreen(navController: NavController, nombre: String, correo: String) {
    val cursosInscritos = com.example.edutechacademy.cursosInscritos

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Mi Perfil", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Nombre: $nombre", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Correo: $correo", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Cursos inscritos: ${cursosInscritos.size}", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}