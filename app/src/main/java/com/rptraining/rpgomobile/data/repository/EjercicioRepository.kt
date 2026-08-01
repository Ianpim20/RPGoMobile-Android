package com.rptraining.rpgomobile.data.repository

import com.rptraining.rpgomobile.data.local.dao.EjercicioDao
import com.rptraining.rpgomobile.model.Ejercicio
import kotlinx.coroutines.flow.Flow

class EjercicioRepository(
    private val ejercicioDao: EjercicioDao
) {

    suspend fun insertar(ejercicio: Ejercicio): Long {
        return ejercicioDao.insertar(ejercicio)
    }

    suspend fun actualizar(ejercicio: Ejercicio) {
        ejercicioDao.actualizar(ejercicio)
    }

    suspend fun eliminar(ejercicio: Ejercicio) {
        ejercicioDao.eliminar(ejercicio)
    }

    fun obtenerPorRutina(rutinaId: Int): Flow<List<Ejercicio>> {
        return ejercicioDao.obtenerPorRutina(rutinaId)
    }

    suspend fun obtenerPorId(ejercicioId: Int): Ejercicio? {
        return ejercicioDao.obtenerPorId(ejercicioId)
    }
}