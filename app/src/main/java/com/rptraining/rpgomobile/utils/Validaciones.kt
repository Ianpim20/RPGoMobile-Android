package com.rptraining.rpgomobile.utils

object Validaciones {

    fun clienteValido(
        nombre: String,
        edad: Int,
        peso: Double,
        altura: Double,
        objetivo: String,
        genero: String
    ): Boolean {
        return nombre.trim().isNotBlank() &&
                edad > 0 &&
                peso > 0.0 &&
                altura > 0.0 &&
                objetivo.trim().isNotBlank() &&
                genero.trim().isNotBlank()
    }

    fun rutinaValida(
        clienteId: Int,
        nombre: String,
        descripcion: String,
        diasPorSemana: Int
    ): Boolean {
        return clienteId > 0 &&
                nombre.trim().isNotBlank() &&
                descripcion.trim().isNotBlank() &&
                diasPorSemana in 1..7
    }

    fun ejercicioValido(
        rutinaId: Int,
        nombre: String,
        grupoMuscular: String,
        series: Int,
        repeticiones: Int,
        descansoSegundos: Int
    ): Boolean {
        return rutinaId > 0 &&
                nombre.trim().isNotBlank() &&
                grupoMuscular.trim().isNotBlank() &&
                series > 0 &&
                repeticiones > 0 &&
                descansoSegundos >= 0
    }

    fun pagoValido(
        clienteId: Int,
        valor: Double,
        fecha: String,
        concepto: String,
        estado: String
    ): Boolean {
        return clienteId > 0 &&
                valor > 0.0 &&
                fecha.trim().isNotBlank() &&
                concepto.trim().isNotBlank() &&
                estado.trim().isNotBlank()
    }

    fun credencialesValidas(
        correo: String,
        clave: String
    ): Boolean {
        return correo.trim().equals(
            "entrenador@rpgo.com",
            ignoreCase = true
        ) && clave == "RpGo2026"
    }
}