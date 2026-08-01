package com.rptraining.rpgomobile.viewmodel

import androidx.lifecycle.ViewModel
import com.rptraining.rpgomobile.data.local.SessionManager
import com.rptraining.rpgomobile.utils.Validaciones
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class LoginUiState(
    val correo: String = "",
    val clave: String = "",
    val autenticado: Boolean = false,
    val mensaje: String? = null
)

class LoginViewModel(
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        LoginUiState(
            correo = sessionManager.obtenerCorreo(),
            autenticado = sessionManager.haySesionActiva()
        )
    )

    val uiState: StateFlow<LoginUiState> =
        _uiState.asStateFlow()

    fun actualizarCorreo(correo: String) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                correo = correo,
                mensaje = null
            )
        }
    }

    fun actualizarClave(clave: String) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                clave = clave,
                mensaje = null
            )
        }
    }

    fun iniciarSesion() {
        val correoLimpio = _uiState.value.correo.trim()
        val claveIngresada = _uiState.value.clave

        if (
            correoLimpio.isBlank() ||
            claveIngresada.isBlank()
        ) {
            _uiState.update { estadoActual ->
                estadoActual.copy(
                    mensaje = "Ingrese el correo y la contraseña."
                )
            }

            return
        }

        val credencialesValidas =
            Validaciones.credencialesValidas(
                correo = correoLimpio,
                clave = claveIngresada
            )

        if (credencialesValidas) {
            sessionManager.guardarSesion(correoLimpio)

            _uiState.update { estadoActual ->
                estadoActual.copy(
                    correo = correoLimpio,
                    clave = "",
                    autenticado = true,
                    mensaje = null
                )
            }
        } else {
            _uiState.update { estadoActual ->
                estadoActual.copy(
                    clave = "",
                    mensaje = "Correo o contraseña incorrectos."
                )
            }
        }
    }

    fun cerrarSesion() {
        sessionManager.cerrarSesion()
        _uiState.value = LoginUiState()
    }
}