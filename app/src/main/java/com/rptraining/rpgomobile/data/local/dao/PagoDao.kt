package com.rptraining.rpgomobile.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.rptraining.rpgomobile.model.Pago
import kotlinx.coroutines.flow.Flow

@Dao
interface PagoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(pago: Pago): Long

    @Update
    suspend fun actualizar(pago: Pago)

    @Delete
    suspend fun eliminar(pago: Pago)

    @Query("SELECT * FROM pagos ORDER BY fecha DESC")
    fun obtenerTodos(): Flow<List<Pago>>

    @Query("SELECT * FROM pagos WHERE clienteId = :clienteId ORDER BY fecha DESC")
    fun obtenerPorCliente(clienteId: Int): Flow<List<Pago>>

    @Query("SELECT * FROM pagos WHERE id = :pagoId LIMIT 1")
    suspend fun obtenerPorId(pagoId: Int): Pago?

    @Query("SELECT COALESCE(SUM(valor), 0.0) FROM pagos WHERE estado = 'Pagado'")
    fun obtenerTotalPagado(): Flow<Double>
}