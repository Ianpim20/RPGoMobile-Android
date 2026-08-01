package com.rptraining.rpgomobile.ui.ejercicios

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.rptraining.rpgomobile.model.Ejercicio

@Composable
fun EjercicioFormDialog(
    ejercicio: Ejercicio?,
    onDismiss: () -> Unit,
    onGuardar: (
        nombre: String,
        grupoMuscular: String,
        series: Int,
        repeticiones: Int,
        descansoSegundos: Int,
        observaciones: String
    ) -> Unit
) {
    var nombre by remember(ejercicio?.id) {
        mutableStateOf(ejercicio?.nombre.orEmpty())
    }

    var grupoMuscular by remember(ejercicio?.id) {
        mutableStateOf(ejercicio?.grupoMuscular.orEmpty())
    }

    var series by remember(ejercicio?.id) {
        mutableStateOf(
            ejercicio?.series
                ?.toString()
                .orEmpty()
        )
    }

    var repeticiones by remember(ejercicio?.id) {
        mutableStateOf(
            ejercicio?.repeticiones
                ?.toString()
                .orEmpty()
        )
    }

    var descansoSegundos by remember(ejercicio?.id) {
        mutableStateOf(
            ejercicio?.descansoSegundos
                ?.toString()
                .orEmpty()
        )
    }

    var observaciones by remember(ejercicio?.id) {
        mutableStateOf(ejercicio?.observaciones.orEmpty())
    }

    val seriesNumero = series.toIntOrNull()
    val repeticionesNumero = repeticiones.toIntOrNull()
    val descansoNumero = descansoSegundos.toIntOrNull()

    val formularioValido =
        nombre.isNotBlank() &&
                grupoMuscular.isNotBlank() &&
                seriesNumero != null &&
                seriesNumero > 0 &&
                repeticionesNumero != null &&
                repeticionesNumero > 0 &&
                descansoNumero != null &&
                descansoNumero >= 0

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (ejercicio == null) {
                    "Registrar ejercicio"
                } else {
                    "Editar ejercicio"
                }
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(
                    rememberScrollState()
                ),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = {
                        nombre = it
                    },
                    label = {
                        Text(text = "Nombre del ejercicio")
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = grupoMuscular,
                    onValueChange = {
                        grupoMuscular = it
                    },
                    label = {
                        Text(text = "Grupo muscular")
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = series,
                    onValueChange = {
                        series = it
                    },
                    label = {
                        Text(text = "Series")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = repeticiones,
                    onValueChange = {
                        repeticiones = it
                    },
                    label = {
                        Text(text = "Repeticiones")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = descansoSegundos,
                    onValueChange = {
                        descansoSegundos = it
                    },
                    label = {
                        Text(text = "Descanso en segundos")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = observaciones,
                    onValueChange = {
                        observaciones = it
                    },
                    label = {
                        Text(text = "Observaciones")
                    },
                    minLines = 2,
                    maxLines = 4,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                enabled = formularioValido,
                onClick = {
                    onGuardar(
                        nombre.trim(),
                        grupoMuscular.trim(),
                        seriesNumero!!,
                        repeticionesNumero!!,
                        descansoNumero!!,
                        observaciones.trim()
                    )
                }
            ) {
                Text(
                    text = if (ejercicio == null) {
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