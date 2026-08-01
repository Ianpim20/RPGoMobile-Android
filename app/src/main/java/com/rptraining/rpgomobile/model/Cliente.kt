package com.rptraining.rpgomobile.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "clientes")
data class Cliente(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val edad: Int,
    val peso: Double,
    val altura: Double,
    val objetivo: String,
    val genero: String,
    val activo: Boolean = true
)