package com.rptraining.rpgomobile.di

import com.rptraining.rpgomobile.data.local.SessionManager
import com.rptraining.rpgomobile.data.repository.ClienteRepository
import com.rptraining.rpgomobile.data.repository.EjercicioRepository
import com.rptraining.rpgomobile.data.repository.PagoRepository
import com.rptraining.rpgomobile.data.repository.RutinaRepository

interface AppContainer {

    val clienteRepository: ClienteRepository

    val rutinaRepository: RutinaRepository

    val ejercicioRepository: EjercicioRepository

    val pagoRepository: PagoRepository

    val sessionManager: SessionManager
}