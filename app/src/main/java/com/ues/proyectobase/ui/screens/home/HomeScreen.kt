package com.ues.proyectobase.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToStudent: () -> Unit,
    onNavigateToTutor: () -> Unit,
    onNavigateToActions: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("App de Tutorías") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Bienvenido al Sistema de Tutorías",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = onNavigateToStudent,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Perfil Estudiante")
            }
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = onNavigateToTutor,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Perfil Tutor")
            }
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = onNavigateToActions,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Acciones de Tutoría")
            }
        }
    }
}
