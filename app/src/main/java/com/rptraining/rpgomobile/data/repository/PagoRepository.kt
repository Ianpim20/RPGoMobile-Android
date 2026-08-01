package com.rptraining.rpgomobile.data.repository

import com.rptraining.rpgomobile.data.local.dao.PagoDao
import com.rptraining.rpgomobile.model.Pago
import kotlinx.coroutines.flow.Flow

class PagoRepository(
    private val pagoDao: PagoDao
) {

    val pagos: Flow<List<Pago>> = pagoDao.obtenerTodos()

    val totalPagado: Flow<Double> = pagoDao.obtenerTotalPagado()

    suspend fun insertar(pago: Pago): Long {
        return pagoDao.insertar(pago)
    }

    suspend fun actualizar(pago: Pago) {
        pagoDao.actualizar(pago)
    }

    suspend fun eliminar(pago: Pago) {
        pagoDao.eliminar(pago)
    }

    fun obtenerPorCliente(clienteId: Int): Flow<List<Pago>> {
        return pagoDao.obtenerPorCliente(clienteId)
    }

    suspend fun obtenerPorId(pagoId: Int): Pago? {
        return pagoDao.obtenerPorId(pagoId)
    }
}