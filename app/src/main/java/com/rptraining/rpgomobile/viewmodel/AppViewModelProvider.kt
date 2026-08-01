package com.rptraining.rpgomobile.viewmodel

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.rptraining.rpgomobile.RpGoApplication

object AppViewModelProvider {

    val Factory = viewModelFactory {

        initializer {
            val application =
                checkNotNull(this[APPLICATION_KEY]) as RpGoApplication

            LoginViewModel(
                sessionManager = application.container.sessionManager
            )
        }

        initializer {
            val application =
                checkNotNull(this[APPLICATION_KEY]) as RpGoApplication

            ClienteViewModel(
                clienteRepository = application.container.clienteRepository
            )
        }

        initializer {
            val application =
                checkNotNull(this[APPLICATION_KEY]) as RpGoApplication

            RutinaViewModel(
                rutinaRepository = application.container.rutinaRepository,
                clienteRepository = application.container.clienteRepository
            )
        }

        initializer {
            val application =
                checkNotNull(this[APPLICATION_KEY]) as RpGoApplication

            PagoViewModel(
                pagoRepository = application.container.pagoRepository,
                clienteRepository = application.container.clienteRepository
            )
        }

        initializer {
            val application =
                checkNotNull(this[APPLICATION_KEY]) as RpGoApplication

            EjercicioViewModel(
                ejercicioRepository = application.container.ejercicioRepository,
                rutinaRepository = application.container.rutinaRepository
            )
        }
    }
}