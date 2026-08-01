package com.rptraining.rpgomobile.ui.rutinas

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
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
import com.rptraining.rpgomobile.model.Cliente
import com.rptraining.rpgomobile.model.Rutina

@Composable
fun RutinaFormDialog(
    rutina: Rutina?,
    clientes: List<Cliente>,
    onDismiss: () -> Unit,
    onGuardar: (
        clienteId: Int,
        nombre: String,
        descripcion: String,
        diasPorSemana: Int
    ) -> Unit
) {
    var clienteIdSeleccionado by remember(rutina?.id) {
        mutableStateOf(
            rutina?.clienteId
                ?: clientes.firstOrNull()?.id
                ?: 0
        )
    }

    var nombre by remember(rutina?.id) {
        mutableStateOf(rutina?.nombre.orEmpty())
    }

    var descripcion by remember(rutina?.id) {
        mutableStateOf(rutina?.descripcion.orEmpty())
    }

    var diasPorSemana by remember(rutina?.id) {
        mutableStateOf(
            rutina?.diasPorSemana
                ?.toString()
                .orEmpty()
        )
    }

    var menuClientesAbierto by remember {
        mutableStateOf(false)
    }

    val clienteSeleccionado = clientes.firstOrNull {
        it.id == clienteIdSeleccionado
    }

    val diasNumero = diasPorSemana.toIntOrNull()

    val formularioValido =
        clienteIdSeleccionado > 0 &&
                nombre.isNotBlank() &&
                descripcion.isNotBlank() &&
                diasNumero != null &&
                diasNumero in 1..7

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (rutina == null) {
                    "Registrar rutina"
                } else {
                    "Editar rutina"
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
                Box(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = clienteSeleccionado?.nombre
                            ?: "Seleccione un cliente",
                        onValueChange = {},
                        readOnly = true,
                        label = {
                            Text(text = "Cliente")
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                menuClientesAbierto = true
                            }
                    )

                    DropdownMenu(
                        expanded = menuClientesAbierto,
                        onDismissRequest = {
                            menuClientesAbierto = false
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        clientes.forEach { cliente ->
                            DropdownMenuItem(
                                text = {
                                    Text(text = cliente.nombre)
                                },
                                onClick = {
                                    clienteIdSeleccionado = cliente.id
                                    menuClientesAbierto = false
                                }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = nombre,
                    onValueChange = {
                        nombre = it
                    },
                    label = {
                        Text(text = "Nombre de la rutina")
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = descripcion,
                    onValueChange = {
                        descripcion = it
                    },
                    label = {
                        Text(text = "Descripción")
                    },
                    minLines = 3,
                    maxLines = 5,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = diasPorSemana,
                    onValueChange = {
                        diasPorSemana = it
                    },
                    label = {
                        Text(text = "Días por semana")
                    },
                    supportingText = {
                        Text(text = "Ingrese un número entre 1 y 7")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                enabled = formularioValido,
                onClick = {
                    onGuardar(
                        clienteIdSeleccionado,
                        nombre.trim(),
                        descripcion.trim(),
                        diasNumero!!
                    )
                }
            ) {
                Text(
                    text = if (rutina == null) {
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