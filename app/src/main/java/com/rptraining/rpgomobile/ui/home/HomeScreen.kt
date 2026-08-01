package com.rptraining.rpgomobile.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onCerrarSesion: () -> Unit,
    onAbrirClientes: () -> Unit,
    onAbrirRutinas: () -> Unit,
    onAbrirPagos: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "RP Go")
                },
                actions = {
                    TextButton(
                        onClick = onCerrarSesion
                    ) {
                        Text(text = "Cerrar sesión")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Gestión de entrenamiento personalizado",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Administra clientes, rutinas, ejercicios y pagos desde una sola aplicación.",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            item {
                ModuloResumenCard(
                    titulo = "Clientes",
                    descripcion = "Registro, consulta, edición y eliminación de clientes.",
                    onClick = onAbrirClientes
                )
            }

            item {
                ModuloResumenCard(
                    titulo = "Rutinas",
                    descripcion = "Creación de planes de entrenamiento y ejercicios asociados a cada cliente.",
                    onClick = onAbrirRutinas
                )
            }

            item {
                ModuloResumenCard(
                    titulo = "Pagos",
                    descripcion = "Control de pagos, conceptos y estados de cuenta.",
                    onClick = onAbrirPagos
                )
            }
        }
    }
}

@Composable
private fun ModuloResumenCard(
    titulo: String,
    descripcion: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = titulo,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = descripcion,
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Abrir módulo",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}