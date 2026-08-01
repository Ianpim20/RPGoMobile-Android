package com.rptraining.rpgomobile.ui.pagos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rptraining.rpgomobile.ui.components.PagoCard
import com.rptraining.rpgomobile.utils.formatearMonedaColombiana
import com.rptraining.rpgomobile.viewmodel.AppViewModelProvider
import com.rptraining.rpgomobile.viewmodel.PagoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PagoScreen(
    viewModel: PagoViewModel = viewModel(
        factory = AppViewModelProvider.Factory
    )
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    var mostrarFormulario by rememberSaveable {
        mutableStateOf(false)
    }

    var pagoSeleccionadoId by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    val pagoSeleccionado = uiState.pagos.firstOrNull {
        it.id == pagoSeleccionadoId
    }

    LaunchedEffect(uiState.mensaje) {
        val mensajeActual = uiState.mensaje

        if (mensajeActual != null) {
            snackbarHostState.showSnackbar(mensajeActual)
            viewModel.limpiarMensaje()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Pagos RP Go")
                }
            )
        },
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    if (uiState.clientes.isEmpty()) {
                        return@FloatingActionButton
                    }

                    pagoSeleccionadoId = null
                    mostrarFormulario = true
                }
            ) {
                Text(
                    text = "+",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }
    ) { innerPadding ->

        if (uiState.clientes.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Primero debe registrar un cliente",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "Los pagos deben asociarse a un cliente existente.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    TotalPagadoCard(
                        totalPagado = uiState.totalPagado
                    )
                }

                if (uiState.pagos.isEmpty()) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "No hay pagos registrados",
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = "Presiona el botón + para registrar un pago.",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                } else {
                    items(
                        items = uiState.pagos,
                        key = { pago ->
                            pago.id
                        }
                    ) { pago ->
                        PagoCard(
                            pago = pago,
                            nombreCliente = viewModel.obtenerNombreCliente(
                                pago.clienteId
                            ),
                            onEditar = {
                                pagoSeleccionadoId = pago.id
                                mostrarFormulario = true
                            },
                            onEliminar = {
                                viewModel.eliminarPago(pago)
                            }
                        )
                    }
                }
            }
        }
    }

    if (mostrarFormulario) {
        PagoFormDialog(
            pago = pagoSeleccionado,
            clientes = uiState.clientes,
            onDismiss = {
                mostrarFormulario = false
                pagoSeleccionadoId = null
            },
            onGuardar = {
                    clienteId,
                    valor,
                    fecha,
                    concepto,
                    estado ->

                if (pagoSeleccionado == null) {
                    viewModel.registrarPago(
                        clienteId = clienteId,
                        valor = valor,
                        fecha = fecha,
                        concepto = concepto,
                        estado = estado
                    )
                } else {
                    viewModel.actualizarPago(
                        pagoSeleccionado.copy(
                            clienteId = clienteId,
                            valor = valor,
                            fecha = fecha,
                            concepto = concepto,
                            estado = estado
                        )
                    )
                }

                mostrarFormulario = false
                pagoSeleccionadoId = null
            }
        )
    }
}

@Composable
private fun TotalPagadoCard(
    totalPagado: Double
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "Total recibido",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = formatearMonedaColombiana(totalPagado),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Solo se suman los pagos con estado Pagado.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}