package com.rptraining.rpgomobile.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.rptraining.rpgomobile.data.local.dao.ClienteDao
import com.rptraining.rpgomobile.data.local.dao.EjercicioDao
import com.rptraining.rpgomobile.data.local.dao.PagoDao
import com.rptraining.rpgomobile.data.local.dao.RutinaDao
import com.rptraining.rpgomobile.model.Cliente
import com.rptraining.rpgomobile.model.Ejercicio
import com.rptraining.rpgomobile.model.Pago
import com.rptraining.rpgomobile.model.Rutina

@Database(
    entities = [
        Cliente::class,
        Rutina::class,
        Ejercicio::class,
        Pago::class
    ],
    version = 1,
    exportSchema = true
)
abstract class RpGoDatabase : RoomDatabase() {

    abstract fun clienteDao(): ClienteDao

    abstract fun rutinaDao(): RutinaDao

    abstract fun ejercicioDao(): EjercicioDao

    abstract fun pagoDao(): PagoDao

    companion object {

        @Volatile
        private var instancia: RpGoDatabase? = null

        fun obtenerInstancia(context: Context): RpGoDatabase {
            return instancia ?: synchronized(this) {
                val nuevaInstancia = Room.databaseBuilder(
                    context.applicationContext,
                    RpGoDatabase::class.java,
                    "rpgo_database"
                ).build()

                instancia = nuevaInstancia
                nuevaInstancia
            }
        }
    }
}