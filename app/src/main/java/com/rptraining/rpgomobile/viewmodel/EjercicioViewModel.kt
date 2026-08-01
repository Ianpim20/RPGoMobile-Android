package com.rptraining.rpgomobile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rptraining.rpgomobile.data.repository.EjercicioRepository
import com.rptraining.rpgomobile.data.repository.RutinaRepository
import com.rptraining.rpgomobile.model.Ejercicio
import com.rptraining.rpgomobile.model.Rutina
import com.rptraining.rpgomobile.utils.Validaciones
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class EjercicioUiState(
    val rutinas: List<Rutina> = emptyList(),
    val ejercicios: List<Ejercicio> = emptyList(),
    val rutinaSeleccionadaId: Int? = null,
    val mensaje: String? = null
)

@OptIn(ExperimentalCoroutinesApi::class)
class EjercicioViewModel(
    private val ejercicioRepository: EjercicioRepository,
    rutinaRepository: RutinaRepository
) : ViewModel() {

    private val rutinaSeleccionadaId = MutableStateFlow<Int?>(null)

    private val mensaje = MutableStateFlow<String?>(null)

    private val ejerciciosSeleccionados =
        rutinaSeleccionadaId.flatMapLatest { rutinaId ->
            if (rutinaId == null) {
                flowOf(emptyList())
            } else {
                ejercicioRepository.obtenerPorRutina(rutinaId)
            }
        }

    val uiState: StateFlow<EjercicioUiState> =
        combine(
            rutinaRepository.rutinas,
            ejerciciosSeleccionados,
            rutinaSeleccionadaId,
            mensaje
        ) { rutinas, ejercicios, rutinaId, mensajeActual ->
            EjercicioUiState(
                rutinas = rutinas,
                ejercicios = ejercicios,
                rutinaSeleccionadaId = rutinaId,
                mensaje = mensajeActual
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = EjercicioUiState()
        )

    fun seleccionarRutina(rutinaId: Int) {
        rutinaSeleccionadaId.value = rutinaId
    }

    fun registrarEjercicio(
        rutinaId: Int,
        nombre: String,
        grupoMuscular: String,
        series: Int,
        repeticiones: Int,
        descansoSegundos: Int,
        observaciones: String
    ) {
        val nombreLimpio = nombre.trim()
        val grupoMuscularLimpio = grupoMuscular.trim()
        val observacionesLimpias = observaciones.trim()

        val datosValidos = Validaciones.ejercicioValido(
            rutinaId = rutinaId,
            nombre = nombreLimpio,
            grupoMuscular = grupoMuscularLimpio,
            series = series,
            repeticiones = repeticiones,
            descansoSegundos = descansoSegundos
        )

        if (!datosValidos) {
            mensaje.value = "Complete correctamente los datos del ejercicio."
            return
        }

        viewModelScope.launch {
            try {
                ejercicioRepository.insertar(
                    Ejercicio(
                        rutinaId = rutinaId,
                        nombre = nombreLimpio,
                        grupoMuscular = grupoMuscularLimpio,
                        series = series,
                        repeticiones = repeticiones,
                        descansoSegundos = descansoSegundos,
                        observaciones = observacionesLimpias
                    )
                )

                mensaje.value = "Ejercicio registrado correctamente."
            } catch (_: Exception) {
                mensaje.value = "No fue posible registrar el ejercicio."
            }
        }
    }

    fun actualizarEjercicio(ejercicio: Ejercicio) {
        val datosValidos = Validaciones.ejercicioValido(
            rutinaId = ejercicio.rutinaId,
            nombre = ejercicio.nombre,
            grupoMuscular = ejercicio.grupoMuscular,
            series = ejercicio.series,
            repeticiones = ejercicio.repeticiones,
            descansoSegundos = ejercicio.descansoSegundos
        )

        if (!datosValidos) {
            mensaje.value = "Los datos del ejercicio no son válidos."
            return
        }

        viewModelScope.launch {
            try {
                ejercicioRepository.actualizar(ejercicio)
                mensaje.value = "Ejercicio actualizado correctamente."
            } catch (_: Exception) {
                mensaje.value = "No fue posible actualizar el ejercicio."
            }
        }
    }

    fun eliminarEjercicio(ejercicio: Ejercicio) {
        viewModelScope.launch {
            try {
                ejercicioRepository.eliminar(ejercicio)
                mensaje.value = "Ejercicio eliminado correctamente."
            } catch (_: Exception) {
                mensaje.value = "No fue posible eliminar el ejercicio."
            }
        }
    }

    fun obtenerNombreRutina(rutinaId: Int): String {
        return uiState.value.rutinas
            .firstOrNull { rutina -> rutina.id == rutinaId }
            ?.nombre
            ?: "Rutina no encontrada"
    }

    fun limpiarMensaje() {
        mensaje.value = null
    }
}