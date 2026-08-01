package com.rptraining.rpgomobile.ui.ejercicios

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
import androidx.compose.material3.TextButton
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
import com.rptraining.rpgomobile.ui.components.EjercicioCard
import com.rptraining.rpgomobile.viewmodel.AppViewModelProvider
import com.rptraining.rpgomobile.viewmodel.EjercicioViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EjercicioScreen(
    rutinaId: Int,
    onVolver: () -> Unit,
    viewModel: EjercicioViewModel = viewModel(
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

    var ejercicioSeleccionadoId by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    val ejercicioSeleccionado = uiState.ejercicios.firstOrNull {
        it.id == ejercicioSeleccionadoId
    }

    LaunchedEffect(rutinaId) {
        viewModel.seleccionarRutina(rutinaId)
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
                    Column {
                        Text(text = "Ejercicios")

                        Text(
                            text = viewModel.obtenerNombreRutina(rutinaId),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                },
                navigationIcon = {
                    TextButton(
                        onClick = onVolver
                    ) {
                        Text(text = "Volver")
                    }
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
                    ejercicioSeleccionadoId = null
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

        if (uiState.ejercicios.isEmpty()) {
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
                        text = "No hay ejercicios registrados",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "Presiona el botón + para agregar un ejercicio.",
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
                    items = uiState.ejercicios,
                    key = { ejercicio ->
                        ejercicio.id
                    }
                ) { ejercicio ->
                    EjercicioCard(
                        ejercicio = ejercicio,
                        onEditar = {
                            ejercicioSeleccionadoId = ejercicio.id
                            mostrarFormulario = true
                        },
                        onEliminar = {
                            viewModel.eliminarEjercicio(ejercicio)
                        }
                    )
                }
            }
        }
    }

    if (mostrarFormulario) {
        EjercicioFormDialog(
            ejercicio = ejercicioSeleccionado,
            onDismiss = {
                mostrarFormulario = false
                ejercicioSeleccionadoId = null
            },
            onGuardar = {
                    nombre,
                    grupoMuscular,
                    series,
                    repeticiones,
                    descansoSegundos,
                    observaciones ->

                if (ejercicioSeleccionado == null) {
                    viewModel.registrarEjercicio(
                        rutinaId = rutinaId,
                        nombre = nombre,
                        grupoMuscular = grupoMuscular,
                        series = series,
                        repeticiones = repeticiones,
                        descansoSegundos = descansoSegundos,
                        observaciones = observaciones
                    )
                } else {
                    viewModel.actualizarEjercicio(
                        ejercicioSeleccionado.copy(
                            rutinaId = rutinaId,
                            nombre = nombre,
                            grupoMuscular = grupoMuscular,
                            series = series,
                            repeticiones = repeticiones,
                            descansoSegundos = descansoSegundos,
                            observaciones = observaciones
                        )
                    )
                }

                mostrarFormulario = false
                ejercicioSeleccionadoId = null
            }
        )
    }
}