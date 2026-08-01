package com.rptraining.rpgomobile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rptraining.rpgomobile.data.repository.ClienteRepository
import com.rptraining.rpgomobile.model.Cliente
import com.rptraining.rpgomobile.utils.Validaciones
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ClienteUiState(
    val clientes: List<Cliente> = emptyList(),
    val mensaje: String? = null
)

class ClienteViewModel(
    private val clienteRepository: ClienteRepository
) : ViewModel() {

    private val mensaje = MutableStateFlow<String?>(null)

    val uiState: StateFlow<ClienteUiState> =
        combine(
            clienteRepository.clientes,
            mensaje
        ) { clientes, mensajeActual ->
            ClienteUiState(
                clientes = clientes,
                mensaje = mensajeActual
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ClienteUiState()
        )

    fun registrarCliente(
        nombre: String,
        edad: Int,
        peso: Double,
        altura: Double,
        objetivo: String,
        genero: String
    ) {
        val nombreLimpio = nombre.trim()
        val objetivoLimpio = objetivo.trim()
        val generoLimpio = genero.trim()

        val datosValidos = Validaciones.clienteValido(
            nombre = nombreLimpio,
            edad = edad,
            peso = peso,
            altura = altura,
            objetivo = objetivoLimpio,
            genero = generoLimpio
        )

        if (!datosValidos) {
            mensaje.value = "Complete correctamente todos los campos."
            return
        }

        viewModelScope.launch {
            try {
                clienteRepository.insertar(
                    Cliente(
                        nombre = nombreLimpio,
                        edad = edad,
                        peso = peso,
                        altura = altura,
                        objetivo = objetivoLimpio,
                        genero = generoLimpio
                    )
                )

                mensaje.value = "Cliente registrado correctamente."
            } catch (_: Exception) {
                mensaje.value = "No fue posible registrar el cliente."
            }
        }
    }

    fun actualizarCliente(cliente: Cliente) {
        val datosValidos = Validaciones.clienteValido(
            nombre = cliente.nombre,
            edad = cliente.edad,
            peso = cliente.peso,
            altura = cliente.altura,
            objetivo = cliente.objetivo,
            genero = cliente.genero
        )

        if (!datosValidos) {
            mensaje.value = "Los datos del cliente no son válidos."
            return
        }

        viewModelScope.launch {
            try {
                clienteRepository.actualizar(cliente)
                mensaje.value = "Cliente actualizado correctamente."
            } catch (_: Exception) {
                mensaje.value = "No fue posible actualizar el cliente."
            }
        }
    }

    fun eliminarCliente(cliente: Cliente) {
        viewModelScope.launch {
            try {
                clienteRepository.eliminar(cliente)
                mensaje.value = "Cliente eliminado correctamente."
            } catch (_: Exception) {
                mensaje.value = "No fue posible eliminar el cliente."
            }
        }
    }

    fun limpiarMensaje() {
        mensaje.value = null
    }
}