package com.rptraining.rpgomobile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rptraining.rpgomobile.data.repository.ClienteRepository
import com.rptraining.rpgomobile.data.repository.PagoRepository
import com.rptraining.rpgomobile.model.Cliente
import com.rptraining.rpgomobile.model.Pago
import com.rptraining.rpgomobile.utils.Validaciones
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class PagoUiState(
    val pagos: List<Pago> = emptyList(),
    val clientes: List<Cliente> = emptyList(),
    val totalPagado: Double = 0.0,
    val mensaje: String? = null
)

class PagoViewModel(
    private val pagoRepository: PagoRepository,
    clienteRepository: ClienteRepository
) : ViewModel() {

    private val mensaje = MutableStateFlow<String?>(null)

    val uiState: StateFlow<PagoUiState> =
        combine(
            pagoRepository.pagos,
            clienteRepository.clientes,
            pagoRepository.totalPagado,
            mensaje
        ) { pagos, clientes, totalPagado, mensajeActual ->
            PagoUiState(
                pagos = pagos,
                clientes = clientes,
                totalPagado = totalPagado,
                mensaje = mensajeActual
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = PagoUiState()
        )

    fun registrarPago(
        clienteId: Int,
        valor: Double,
        fecha: String,
        concepto: String,
        estado: String
    ) {
        val fechaLimpia = fecha.trim()
        val conceptoLimpio = concepto.trim()
        val estadoLimpio = estado.trim()

        val datosValidos = Validaciones.pagoValido(
            clienteId = clienteId,
            valor = valor,
            fecha = fechaLimpia,
            concepto = conceptoLimpio,
            estado = estadoLimpio
        )

        if (!datosValidos) {
            mensaje.value = "Complete correctamente los datos del pago."
            return
        }

        viewModelScope.launch {
            try {
                pagoRepository.insertar(
                    Pago(
                        clienteId = clienteId,
                        valor = valor,
                        fecha = fechaLimpia,
                        concepto = conceptoLimpio,
                        estado = estadoLimpio
                    )
                )

                mensaje.value = "Pago registrado correctamente."
            } catch (_: Exception) {
                mensaje.value = "No fue posible registrar el pago."
            }
        }
    }

    fun actualizarPago(pago: Pago) {
        val datosValidos = Validaciones.pagoValido(
            clienteId = pago.clienteId,
            valor = pago.valor,
            fecha = pago.fecha,
            concepto = pago.concepto,
            estado = pago.estado
        )

        if (!datosValidos) {
            mensaje.value = "Los datos del pago no son válidos."
            return
        }

        viewModelScope.launch {
            try {
                pagoRepository.actualizar(pago)
                mensaje.value = "Pago actualizado correctamente."
            } catch (_: Exception) {
                mensaje.value = "No fue posible actualizar el pago."
            }
        }
    }

    fun eliminarPago(pago: Pago) {
        viewModelScope.launch {
            try {
                pagoRepository.eliminar(pago)
                mensaje.value = "Pago eliminado correctamente."
            } catch (_: Exception) {
                mensaje.value = "No fue posible eliminar el pago."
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