package com.ues.proyectobase.ui.screens.tutor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TutorActionsScreen(onBack: () -> Unit) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Estudiantes", "Reuniones", "Avisos")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Acciones del Tutor") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, title ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        label = { Text(title) },
                        icon = {
                            when (index) {
                                0 -> Icon(Icons.Default.List, contentDescription = null)
                                1 -> Icon(Icons.Default.Add, contentDescription = null)
                                2 -> Icon(Icons.Default.Send, contentDescription = null)
                            }
                        }
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (selectedTab) {
                0 -> StudentListSection()
                1 -> ScheduleMeetingSection()
                2 -> SendAvisoSection()
            }
        }
    }
}

@Composable
fun StudentListSection() {
    // Datos de ejemplo
    val students = listOf(
        "Exp 101 - Juan Pérez - juan@mail.com",
        "Exp 102 - María García - maria@mail.com",
        "Exp 103 - Pedro Lopez - pedro@mail.com"
    )

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Lista de Tutorados", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { /* Lógica para cargar lista */ }) {
            Text("Cargar Nueva Lista")
        }
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(students) { student ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Email, contentDescription = null)
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(student)
                    }
                }
            }
        }
    }
}

@Composable
fun ScheduleMeetingSection() {
    var titulo by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Agendar Reunión", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(value = titulo, onValueChange = { titulo = it }, label = { Text("Título de la reunión") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = fecha, onValueChange = { fecha = it }, label = { Text("Fecha (DD/MM/AAAA)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = hora, onValueChange = { hora = it }, label = { Text("Hora") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = { /* Agendar */ }, modifier = Modifier.align(Alignment.End)) {
            Text("Agendar")
        }
    }
}

@Composable
fun SendAvisoSection() {
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Enviar Aviso", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(
            value = mensaje,
            onValueChange = { mensaje = it },
            label = { Text("Mensaje") },
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            maxLines = 5
        )
        Button(onClick = { /* Enviar */ }, modifier = Modifier.align(Alignment.End)) {
            Icon(Icons.Default.Send, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Enviar a todos")
        }
    }
}
