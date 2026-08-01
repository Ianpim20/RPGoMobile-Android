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
import com.rptraining.rpgomobile.model.Cliente

@Composable
fun ClienteCard(
    cliente: Cliente,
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
                text = cliente.nombre,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Objetivo: ${cliente.objetivo}",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Edad: ${cliente.edad} años",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Peso: ${cliente.peso} kg",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Altura: ${cliente.altura} m",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Género: ${cliente.genero}",
                style = MaterialTheme.typography.bodyMedium
            )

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