package com.rptraining.rpgomobile.utils

import java.text.NumberFormat
import java.util.Locale

fun formatearMonedaColombiana(valor: Double): String {
    val formato = NumberFormat.getCurrencyInstance(
        Locale("es", "CO")
    )

    formato.maximumFractionDigits = 0
    formato.minimumFractionDigits = 0

    return formato.format(valor)
}