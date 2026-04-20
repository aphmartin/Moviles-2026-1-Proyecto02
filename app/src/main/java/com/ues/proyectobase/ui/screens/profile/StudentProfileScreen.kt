package com.ues.proyectobase.ui.screens.profile

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentProfileScreen(onBack: () -> Unit) {
    var expediente by remember { mutableStateOf("") }
    var nombres by remember { mutableStateOf("") }
    var apellido1 by remember { mutableStateOf("") }
    var apellido2 by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var celular by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Perfil del Estudiante") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = expediente,
                onValueChange = { expediente = it },
                label = { Text("Número de Expediente") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = nombres,
                onValueChange = { nombres = it },
                label = { Text("Nombre(s)") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = apellido1,
                onValueChange = { apellido1 = it },
                label = { Text("Primer Apellido") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = apellido2,
                onValueChange = { apellido2 = it },
                label = { Text("Segundo Apellido") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = correo,
                onValueChange = { correo = it },
                label = { Text("Correo Personal") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = celular,
                onValueChange = { celular = it },
                label = { Text("Número de Celular") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { /* Lógica para guardar */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Perfil")
            }
        }
    }
}
