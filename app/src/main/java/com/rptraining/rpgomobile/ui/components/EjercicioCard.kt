package com.rptraining.rpgomobile.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rptraining.rpgomobile.model.Ejercicio

@Composable
fun EjercicioCard(
    ejercicio: Ejercicio,
    onEditar: () -> Unit,
    onEliminar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = ejercicio.nombre,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Grupo muscular: ${ejercicio.grupoMuscular}",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "${ejercicio.series} series de " +
                        "${ejercicio.repeticiones} repeticiones",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Descanso: ${ejercicio.descansoSegundos} segundos",
                style = MaterialTheme.typography.bodyMedium
            )

            if (ejercicio.observaciones.isNotBlank()) {
                Text(
                    text = "Observaciones: ${ejercicio.observaciones}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick = onEditar
                ) {
                    Text(text = "Editar")
                }

                TextButton(
                    onClick = onEliminar
                ) {
                    Text(text = "Eliminar")
                }
            }
        }
    }
}