package com.rptraining.rpgomobile.ui.rutinas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rptraining.rpgomobile.ui.components.RutinaCard
import com.rptraining.rpgomobile.ui.ejercicios.EjercicioScreen
import com.rptraining.rpgomobile.viewmodel.AppViewModelProvider
import com.rptraining.rpgomobile.viewmodel.RutinaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RutinaScreen(
    viewModel: RutinaViewModel = viewModel(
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

    var rutinaSeleccionadaId by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    var rutinaEjerciciosId by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    val rutinaSeleccionada = uiState.rutinas.firstOrNull {
        it.id == rutinaSeleccionadaId
    }

    val rutinaParaEjercicios = rutinaEjerciciosId

    if (rutinaParaEjercicios != null) {
        EjercicioScreen(
            rutinaId = rutinaParaEjercicios,
            onVolver = {
                rutinaEjerciciosId = null
            }
        )

        return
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
                    Text(text = "Rutinas RP Go")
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

                    rutinaSeleccionadaId = null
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

        when {
            uiState.clientes.isEmpty() -> {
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
                            text = "Las rutinas deben asignarse a un cliente existente.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            uiState.rutinas.isEmpty() -> {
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
                            text = "No hay rutinas registradas",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = "Presiona el botón + para crear una rutina.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = uiState.rutinas,
                        key = { rutina ->
                            rutina.id
                        }
                    ) { rutina ->
                        RutinaCard(
                            rutina = rutina,
                            nombreCliente = viewModel.obtenerNombreCliente(
                                rutina.clienteId
                            ),
                            onEjercicios = {
                                rutinaEjerciciosId = rutina.id
                            },
                            onEditar = {
                                rutinaSeleccionadaId = rutina.id
                                mostrarFormulario = true
                            },
                            onEliminar = {
                                viewModel.eliminarRutina(rutina)
                            }
                        )
                    }
                }
            }
        }
    }

    if (mostrarFormulario) {
        RutinaFormDialog(
            rutina = rutinaSeleccionada,
            clientes = uiState.clientes,
            onDismiss = {
                mostrarFormulario = false
                rutinaSeleccionadaId = null
            },
            onGuardar = {
                    clienteId,
                    nombre,
                    descripcion,
                    diasPorSemana ->

                if (rutinaSeleccionada == null) {
                    viewModel.registrarRutina(
                        clienteId = clienteId,
                        nombre = nombre,
                        descripcion = descripcion,
                        diasPorSemana = diasPorSemana
                    )
                } else {
                    viewModel.actualizarRutina(
                        rutinaSeleccionada.copy(
                            clienteId = clienteId,
                            nombre = nombre,
                            descripcion = descripcion,
                            diasPorSemana = diasPorSemana
                        )
                    )
                }

                mostrarFormulario = false
                rutinaSeleccionadaId = null
            }
        )
    }
}