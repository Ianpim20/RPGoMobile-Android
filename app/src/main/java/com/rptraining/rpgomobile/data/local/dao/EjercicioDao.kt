package com.rptraining.rpgomobile.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.rptraining.rpgomobile.model.Ejercicio
import kotlinx.coroutines.flow.Flow

@Dao
interface EjercicioDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(ejercicio: Ejercicio): Long

    @Update
    suspend fun actualizar(ejercicio: Ejercicio)

    @Delete
    suspend fun eliminar(ejercicio: Ejercicio)

    @Query("SELECT * FROM ejercicios WHERE rutinaId = :rutinaId ORDER BY id ASC")
    fun obtenerPorRutina(rutinaId: Int): Flow<List<Ejercicio>>

    @Query("SELECT * FROM ejercicios WHERE id = :ejercicioId LIMIT 1")
    suspend fun obtenerPorId(ejercicioId: Int): Ejercicio?
}