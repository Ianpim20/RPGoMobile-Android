package com.rptraining.rpgomobile.data.repository

import com.rptraining.rpgomobile.data.local.dao.ClienteDao
import com.rptraining.rpgomobile.model.Cliente
import kotlinx.coroutines.flow.Flow

class ClienteRepository(
    private val clienteDao: ClienteDao
) {

    val clientes: Flow<List<Cliente>> = clienteDao.obtenerTodos()

    suspend fun insertar(cliente: Cliente): Long {
        return clienteDao.insertar(cliente)
    }

    suspend fun actualizar(cliente: Cliente) {
        clienteDao.actualizar(cliente)
    }

    suspend fun eliminar(cliente: Cliente) {
        clienteDao.eliminar(cliente)
    }

    suspend fun obtenerPorId(clienteId: Int): Cliente? {
        return clienteDao.obtenerPorId(clienteId)
    }

    suspend fun contarClientes(): Int {
        return clienteDao.contarClientes()
    }
}