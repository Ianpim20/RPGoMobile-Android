package com.rptraining.rpgomobile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rptraining.rpgomobile.data.repository.ClienteRepository
import com.rptraining.rpgomobile.data.repository.RutinaRepository
import com.rptraining.rpgomobile.model.Cliente
import com.rptraining.rpgomobile.model.Rutina
import com.rptraining.rpgomobile.utils.Validaciones
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class RutinaUiState(
    val rutinas: List<Rutina> = emptyList(),
    val clientes: List<Cliente> = emptyList(),
    val mensaje: String? = null
)

class RutinaViewModel(
    private val rutinaRepository: RutinaRepository,
    clienteRepository: ClienteRepository
) : ViewModel() {

    private val mensaje = MutableStateFlow<String?>(null)

    val uiState: StateFlow<RutinaUiState> =
        combine(
            rutinaRepository.rutinas,
            clienteRepository.clientes,
            mensaje
        ) { rutinas, clientes, mensajeActual ->
            RutinaUiState(
                rutinas = rutinas,
                clientes = clientes,
                mensaje = mensajeActual
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = RutinaUiState()
        )

    fun registrarRutina(
        clienteId: Int,
        nombre: String,
        descripcion: String,
        diasPorSemana: Int
    ) {
        val nombreLimpio = nombre.trim()
        val descripcionLimpia = descripcion.trim()

        val datosValidos = Validaciones.rutinaValida(
            clienteId = clienteId,
            nombre = nombreLimpio,
            descripcion = descripcionLimpia,
            diasPorSemana = diasPorSemana
        )

        if (!datosValidos) {
            mensaje.value = "Complete correctamente los datos de la rutina."
            return
        }

        viewModelScope.launch {
            try {
                rutinaRepository.insertar(
                    Rutina(
                        clienteId = clienteId,
                        nombre = nombreLimpio,
                        descripcion = descripcionLimpia,
                        diasPorSemana = diasPorSemana
                    )
                )

                mensaje.value = "Rutina registrada correctamente."
            } catch (_: Exception) {
                mensaje.value = "No fue posible registrar la rutina."
            }
        }
    }

    fun actualizarRutina(rutina: Rutina) {
        val datosValidos = Validaciones.rutinaValida(
            clienteId = rutina.clienteId,
            nombre = rutina.nombre,
            descripcion = rutina.descripcion,
            diasPorSemana = rutina.diasPorSemana
        )

        if (!datosValidos) {
            mensaje.value = "Los datos de la rutina no son válidos."
            return
        }

        viewModelScope.launch {
            try {
                rutinaRepository.actualizar(rutina)
                mensaje.value = "Rutina actualizada correctamente."
            } catch (_: Exception) {
                mensaje.value = "No fue posible actualizar la rutina."
            }
        }
    }

    fun eliminarRutina(rutina: Rutina) {
        viewModelScope.launch {
            try {
                rutinaRepository.eliminar(rutina)
                mensaje.value = "Rutina eliminada correctamente."
            } catch (_: Exception) {
                mensaje.value = "No fue posible eliminar la rutina."
            }
        }
    }

    fun obtenerNombreCliente(clienteId: Int): String {
        return uiState.value.clientes
            .firstOrNull { cliente -> cliente.id == clienteId }
            ?.nombre
            ?: "Cliente no encontrado"
    }

    fun limpiarMensaje() {
        mensaje.value = null
    }
}