package com.rptraining.rpgomobile.utils

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidacionesTest {

    @Test
    fun clienteConDatosCorrectosEsValido() {
        val resultado = Validaciones.clienteValido(
            nombre = "Iván Pimienta",
            edad = 35,
            peso = 85.0,
            altura = 1.80,
            objetivo = "Ganar masa muscular",
            genero = "Masculino"
        )

        assertTrue(resultado)
    }

    @Test
    fun clienteConEdadInvalidaNoEsValido() {
        val resultado = Validaciones.clienteValido(
            nombre = "Iván Pimienta",
            edad = 0,
            peso = 85.0,
            altura = 1.80,
            objetivo = "Ganar masa muscular",
            genero = "Masculino"
        )

        assertFalse(resultado)
    }

    @Test
    fun rutinaConDatosCorrectosEsValida() {
        val resultado = Validaciones.rutinaValida(
            clienteId = 1,
            nombre = "Rutina de hipertrofia",
            descripcion = "Entrenamiento de cinco días",
            diasPorSemana = 5
        )

        assertTrue(resultado)
    }

    @Test
    fun rutinaConOchoDiasNoEsValida() {
        val resultado = Validaciones.rutinaValida(
            clienteId = 1,
            nombre = "Rutina incorrecta",
            descripcion = "Cantidad de días inválida",
            diasPorSemana = 8
        )

        assertFalse(resultado)
    }

    @Test
    fun ejercicioConDatosCorrectosEsValido() {
        val resultado = Validaciones.ejercicioValido(
            rutinaId = 1,
            nombre = "Press de banca",
            grupoMuscular = "Pecho",
            series = 4,
            repeticiones = 10,
            descansoSegundos = 90
        )

        assertTrue(resultado)
    }

    @Test
    fun ejercicioSinRepeticionesNoEsValido() {
        val resultado = Validaciones.ejercicioValido(
            rutinaId = 1,
            nombre = "Press de banca",
            grupoMuscular = "Pecho",
            series = 4,
            repeticiones = 0,
            descansoSegundos = 90
        )

        assertFalse(resultado)
    }

    @Test
    fun pagoConDatosCorrectosEsValido() {
        val resultado = Validaciones.pagoValido(
            clienteId = 1,
            valor = 150000.0,
            fecha = "2026-07-31",
            concepto = "Mensualidad agosto",
            estado = "Pagado"
        )

        assertTrue(resultado)
    }

    @Test
    fun pagoConValorNegativoNoEsValido() {
        val resultado = Validaciones.pagoValido(
            clienteId = 1,
            valor = -50000.0,
            fecha = "2026-07-31",
            concepto = "Mensualidad",
            estado = "Pagado"
        )

        assertFalse(resultado)
    }

    @Test
    fun credencialesAcademicasSonValidas() {
        val resultado = Validaciones.credencialesValidas(
            correo = "entrenador@rpgo.com",
            clave = "RpGo2026"
        )

        assertTrue(resultado)
    }

    @Test
    fun claveIncorrectaNoPermiteAcceso() {
        val resultado = Validaciones.credencialesValidas(
            correo = "entrenador@rpgo.com",
            clave = "ClaveIncorrecta"
        )

        assertFalse(resultado)
    }
}