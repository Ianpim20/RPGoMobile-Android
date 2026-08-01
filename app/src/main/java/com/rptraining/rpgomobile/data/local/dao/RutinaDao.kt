package com.rptraining.rpgomobile.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.rptraining.rpgomobile.model.Rutina
import kotlinx.coroutines.flow.Flow

@Dao
interface RutinaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(rutina: Rutina): Long

    @Update
    suspend fun actualizar(rutina: Rutina)

    @Delete
    suspend fun eliminar(rutina: Rutina)

    @Query("SELECT * FROM rutinas ORDER BY nombre ASC")
    fun obtenerTodas(): Flow<List<Rutina>>

    @Query("SELECT * FROM rutinas WHERE clienteId = :clienteId ORDER BY nombre ASC")
    fun obtenerPorCliente(clienteId: Int): Flow<List<Rutina>>

    @Query("SELECT * FROM rutinas WHERE id = :rutinaId LIMIT 1")
    suspend fun obtenerPorId(rutinaId: Int): Rutina?
}