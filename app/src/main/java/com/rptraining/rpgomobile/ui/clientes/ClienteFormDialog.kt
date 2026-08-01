package com.rptraining.rpgomobile.ui.clientes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.rptraining.rpgomobile.model.Cliente

@Composable
fun ClienteFormDialog(
    cliente: Cliente?,
    onDismiss: () -> Unit,
    onGuardar: (
        nombre: String,
        edad: Int,
        peso: Double,
        altura: Double,
        objetivo: String,
        genero: String
    ) -> Unit
) {
    var nombre by remember(cliente?.id) {
        mutableStateOf(cliente?.nombre.orEmpty())
    }

    var edad by remember(cliente?.id) {
        mutableStateOf(cliente?.edad?.toString().orEmpty())
    }

    var peso by remember(cliente?.id) {
        mutableStateOf(cliente?.peso?.toString().orEmpty())
    }

    var altura by remember(cliente?.id) {
        mutableStateOf(cliente?.altura?.toString().orEmpty())
    }

    var objetivo by remember(cliente?.id) {
        mutableStateOf(cliente?.objetivo.orEmpty())
    }

    var genero by remember(cliente?.id) {
        mutableStateOf(cliente?.genero.orEmpty())
    }

    val edadNumero = edad.toIntOrNull()

    val pesoNumero = peso
        .replace(",", ".")
        .toDoubleOrNull()

    val alturaNumero = altura
        .replace(",", ".")
        .toDoubleOrNull()

    val formularioValido =
        nombre.isNotBlank() &&
                edadNumero != null &&
                edadNumero > 0 &&
                pesoNumero != null &&
                pesoNumero > 0.0 &&
                alturaNumero != null &&
                alturaNumero > 0.0 &&
                objetivo.isNotBlank() &&
                genero.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (cliente == null) {
                    "Registrar cliente"
                } else {
                    "Editar cliente"
                }
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = androidx.compose.ui.Modifier
                    .verticalScroll(rememberScrollState())
            ) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre completo") },
                    singleLine = true
                )

                OutlinedTextField(
                    value = edad,
                    onValueChange = { edad = it },
                    label = { Text("Edad") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    singleLine = true
                )

                OutlinedTextField(
                    value = peso,
                    onValueChange = { peso = it },
                    label = { Text("Peso en kilogramos") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    ),
                    singleLine = true
                )

                OutlinedTextField(
                    value = altura,
                    onValueChange = { altura = it },
                    label = { Text("Altura en metros") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    ),
                    singleLine = true
                )

                OutlinedTextField(
                    value = objetivo,
                    onValueChange = { objetivo = it },
                    label = { Text("Objetivo") },
                    singleLine = true
                )

                OutlinedTextField(
                    value = genero,
                    onValueChange = { genero = it },
                    label = { Text("Género") },
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                enabled = formularioValido,
                onClick = {
                    onGuardar(
                        nombre.trim(),
                        edadNumero!!,
                        pesoNumero!!,
                        alturaNumero!!,
                        objetivo.trim(),
                        genero.trim()
                    )
                }
            ) {
                Text(
                    text = if (cliente == null) {
                        "Registrar"
                    } else {
                        "Guardar"
                    }
                )
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text(text = "Cancelar")
            }
        }
    )
}