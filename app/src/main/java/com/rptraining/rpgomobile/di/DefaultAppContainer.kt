package com.rptraining.rpgomobile.di

import android.content.Context
import com.rptraining.rpgomobile.data.local.RpGoDatabase
import com.rptraining.rpgomobile.data.local.SessionManager
import com.rptraining.rpgomobile.data.repository.ClienteRepository
import com.rptraining.rpgomobile.data.repository.EjercicioRepository
import com.rptraining.rpgomobile.data.repository.PagoRepository
import com.rptraining.rpgomobile.data.repository.RutinaRepository

class DefaultAppContainer(
    context: Context
) : AppContainer {

    private val database: RpGoDatabase =
        RpGoDatabase.obtenerInstancia(context)

    override val clienteRepository: ClienteRepository =
        ClienteRepository(database.clienteDao())

    override val rutinaRepository: RutinaRepository =
        RutinaRepository(database.rutinaDao())

    override val ejercicioRepository: EjercicioRepository =
        EjercicioRepository(database.ejercicioDao())

    override val pagoRepository: PagoRepository =
        PagoRepository(database.pagoDao())

    override val sessionManager: SessionManager =
        SessionManager(context)
}