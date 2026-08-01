package com.rptraining.rpgomobile.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rptraining.rpgomobile.ui.clientes.ClienteScreen
import com.rptraining.rpgomobile.ui.home.HomeScreen
import com.rptraining.rpgomobile.ui.login.LoginScreen
import com.rptraining.rpgomobile.ui.pagos.PagoScreen
import com.rptraining.rpgomobile.ui.rutinas.RutinaScreen
import com.rptraining.rpgomobile.viewmodel.AppViewModelProvider
import com.rptraining.rpgomobile.viewmodel.LoginViewModel

@Composable
fun RpGoApp(
    loginViewModel: LoginViewModel = viewModel(
        factory = AppViewModelProvider.Factory
    )
) {
    val loginUiState by
    loginViewModel.uiState.collectAsStateWithLifecycle()

    if (!loginUiState.autenticado) {
        LoginScreen(
            uiState = loginUiState,
            onCorreoChange = loginViewModel::actualizarCorreo,
            onClaveChange = loginViewModel::actualizarClave,
            onIngresar = loginViewModel::iniciarSesion
        )

        return
    }

    var destinoActual by rememberSaveable {
        mutableStateOf(AppDestination.INICIO)
    }

    Scaffold(
        contentWindowInsets = WindowInsets(
            left = 0,
            top = 0,
            right = 0,
            bottom = 0
        ),
        bottomBar = {
            NavigationBar {
                AppDestination.values().forEach { destino ->
                    NavigationBarItem(
                        selected = destinoActual == destino,
                        onClick = {
                            destinoActual = destino
                        },
                        icon = {
                            Text(
                                text = destino.simbolo,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        label = {
                            Text(text = destino.titulo)
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (destinoActual) {
                AppDestination.INICIO -> {
                    HomeScreen(
                        onCerrarSesion = {
                            destinoActual = AppDestination.INICIO
                            loginViewModel.cerrarSesion()
                        },
                        onAbrirClientes = {
                            destinoActual = AppDestination.CLIENTES
                        },
                        onAbrirRutinas = {
                            destinoActual = AppDestination.RUTINAS
                        },
                        onAbrirPagos = {
                            destinoActual = AppDestination.PAGOS
                        }
                    )
                }

                AppDestination.CLIENTES -> {
                    ClienteScreen()
                }

                AppDestination.RUTINAS -> {
                    RutinaScreen()
                }

                AppDestination.PAGOS -> {
                    PagoScreen()
                }
            }
        }
    }
}