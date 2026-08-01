package com.rptraining.rpgomobile.ui.clientes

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
import com.rptraining.rpgomobile.ui.components.ClienteCard
import com.rptraining.rpgomobile.viewmodel.AppViewModelProvider
import com.rptraining.rpgomobile.viewmodel.ClienteViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClienteScreen(
    viewModel: ClienteViewModel = viewModel(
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

    var clienteSeleccionadoId by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    val clienteSeleccionado = uiState.clientes.firstOrNull {
        it.id == clienteSeleccionadoId
    }

    LaunchedEffect(uiState.mensaje) {
        val mensaje = uiState.mensaje

        if (mensaje != null) {
            snackbarHostState.showSnackbar(mensaje)
            viewModel.limpiarMensaje()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Clientes RP Go")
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
                    clienteSeleccionadoId = null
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
                        text = "No hay clientes registrados",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "Presiona el botón + para agregar el primer cliente.",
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
                items(
                    items = uiState.clientes,
                    key = { cliente -> cliente.id }
                ) { cliente ->
                    ClienteCard(
                        cliente = cliente,
                        onEditar = {
                            clienteSeleccionadoId = cliente.id
                            mostrarFormulario = true
                        },
                        onEliminar = {
                            viewModel.eliminarCliente(cliente)
                        }
                    )
                }
            }
        }
    }

    if (mostrarFormulario) {
        ClienteFormDialog(
            cliente = clienteSeleccionado,
            onDismiss = {
                mostrarFormulario = false
                clienteSeleccionadoId = null
            },
            onGuardar = {
                    nombre,
                    edad,
                    peso,
                    altura,
                    objetivo,
                    genero ->

                if (clienteSeleccionado == null) {
                    viewModel.registrarCliente(
                        nombre = nombre,
                        edad = edad,
                        peso = peso,
                        altura = altura,
                        objetivo = objetivo,
                        genero = genero
                    )
                } else {
                    viewModel.actualizarCliente(
                        clienteSeleccionado.copy(
                            nombre = nombre,
                            edad = edad,
                            peso = peso,
                            altura = altura,
                            objetivo = objetivo,
                            genero = genero
                        )
                    )
                }

                mostrarFormulario = false
                clienteSeleccionadoId = null
            }
        )
    }
}