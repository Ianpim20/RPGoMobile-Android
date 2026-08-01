package com.rptraining.rpgomobile.navigation

enum class AppDestination(
    val titulo: String,
    val simbolo: String
) {
    INICIO(
        titulo = "Inicio",
        simbolo = "I"
    ),
    CLIENTES(
        titulo = "Clientes",
        simbolo = "C"
    ),
    RUTINAS(
        titulo = "Rutinas",
        simbolo = "R"
    ),
    PAGOS(
        titulo = "Pagos",
        simbolo = "P"
    )
}