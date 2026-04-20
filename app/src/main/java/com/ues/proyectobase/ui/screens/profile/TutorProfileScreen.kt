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
fun TutorProfileScreen(onBack: () -> Unit) {
    var rfc by remember { mutableStateOf("") }
    var nombres by remember { mutableStateOf("") }
    var apellido1 by remember { mutableStateOf("") }
    var apellido2 by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var anio by remember { mutableStateOf("") }
    var periodo by remember { mutableStateOf("1") } // 1, 2 o 3

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Perfil del Tutor") },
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
                value = rfc,
                onValueChange = { rfc = it },
                label = { Text("RFC") },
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
                label = { Text("Correo Institucional") },
                modifier = Modifier.fillMaxWidth()
            )
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = anio,
                    onValueChange = { anio = it },
                    label = { Text("Año") },
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = periodo,
                    onValueChange = { periodo = it },
                    label = { Text("Periodo (1, 2, 3)") },
                    modifier = Modifier.weight(1f)
                )
            }

            Text(
                text = "1: Ene-May | 2: Ago-Dic | 3: Verano",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary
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
