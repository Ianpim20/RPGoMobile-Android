package com.rptraining.rpgomobile.data.repository

import com.rptraining.rpgomobile.data.local.dao.RutinaDao
import com.rptraining.rpgomobile.model.Rutina
import kotlinx.coroutines.flow.Flow

class RutinaRepository(
    private val rutinaDao: RutinaDao
) {

    val rutinas: Flow<List<Rutina>> = rutinaDao.obtenerTodas()

    suspend fun insertar(rutina: Rutina): Long {
        return rutinaDao.insertar(rutina)
    }

    suspend fun actualizar(rutina: Rutina) {
        rutinaDao.actualizar(rutina)
    }

    suspend fun eliminar(rutina: Rutina) {
        rutinaDao.eliminar(rutina)
    }

    fun obtenerPorCliente(clienteId: Int): Flow<List<Rutina>> {
        return rutinaDao.obtenerPorCliente(clienteId)
    }

    suspend fun obtenerPorId(rutinaId: Int): Rutina? {
        return rutinaDao.obtenerPorId(rutinaId)
    }
}