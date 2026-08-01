package com.rptraining.rpgomobile.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "ejercicios",
    foreignKeys = [
        ForeignKey(
            entity = Rutina::class,
            parentColumns = ["id"],
            childColumns = ["rutinaId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["rutinaId"])
    ]
)
data class Ejercicio(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val rutinaId: Int,
    val nombre: String,
    val grupoMuscular: String,
    val series: Int,
    val repeticiones: Int,
    val descansoSegundos: Int,
    val observaciones: String = ""
)