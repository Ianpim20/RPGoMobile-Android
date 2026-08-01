package com.rptraining.rpgomobile.ui.pagos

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
import androidx.compose.material3.OutlinedButton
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
import com.rptraining.rpgomobile.model.Pago

@Composable
fun PagoFormDialog(
    pago: Pago?,
    clientes: List<Cliente>,
    onDismiss: () -> Unit,
    onGuardar: (
        clienteId: Int,
        valor: Double,
        fecha: String,
        concepto: String,
        estado: String
    ) -> Unit
) {
    var clienteIdSeleccionado by remember(pago?.id) {
        mutableStateOf(
            pago?.clienteId
                ?: clientes.firstOrNull()?.id
                ?: 0
        )
    }

    var valor by remember(pago?.id) {
        mutableStateOf(
            pago?.valor
                ?.toString()
                .orEmpty()
        )
    }

    var fecha by remember(pago?.id) {
        mutableStateOf(pago?.fecha.orEmpty())
    }

    var concepto by remember(pago?.id) {
        mutableStateOf(pago?.concepto.orEmpty())
    }

    var estado by remember(pago?.id) {
        mutableStateOf(pago?.estado ?: "Pagado")
    }

    var menuClientesAbierto by remember {
        mutableStateOf(false)
    }

    var menuEstadoAbierto by remember {
        mutableStateOf(false)
    }

    val clienteSeleccionado = clientes.firstOrNull {
        it.id == clienteIdSeleccionado
    }

    val valorNumero = valor
        .replace(",", ".")
        .toDoubleOrNull()

    val estadosDisponibles = listOf(
        "Pagado",
        "Pendiente"
    )

    val formularioValido =
        clienteIdSeleccionado > 0 &&
                valorNumero != null &&
                valorNumero > 0.0 &&
                fecha.isNotBlank() &&
                concepto.isNotBlank() &&
                estado.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (pago == null) {
                    "Registrar pago"
                } else {
                    "Editar pago"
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
                    OutlinedButton(
                        onClick = {
                            menuClientesAbierto = true
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = clienteSeleccionado?.nombre
                                ?: "Seleccionar cliente"
                        )
                    }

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
                    value = valor,
                    onValueChange = {
                        valor = it
                    },
                    label = {
                        Text(text = "Valor del pago")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    ),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = fecha,
                    onValueChange = {
                        fecha = it
                    },
                    label = {
                        Text(text = "Fecha")
                    },
                    supportingText = {
                        Text(text = "Formato: AAAA-MM-DD")
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = concepto,
                    onValueChange = {
                        concepto = it
                    },
                    label = {
                        Text(text = "Concepto")
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Box(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedButton(
                        onClick = {
                            menuEstadoAbierto = true
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = "Estado: $estado")
                    }

                    DropdownMenu(
                        expanded = menuEstadoAbierto,
                        onDismissRequest = {
                            menuEstadoAbierto = false
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        estadosDisponibles.forEach { opcion ->
                            DropdownMenuItem(
                                text = {
                                    Text(text = opcion)
                                },
                                onClick = {
                                    estado = opcion
                                    menuEstadoAbierto = false
                                }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                enabled = formularioValido,
                onClick = {
                    onGuardar(
                        clienteIdSeleccionado,
                        valorNumero!!,
                        fecha.trim(),
                        concepto.trim(),
                        estado
                    )
                }
            ) {
                Text(
                    text = if (pago == null) {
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