package com.juniordev.daniq.core.common.formatters

import java.text.NumberFormat
import java.util.*

/**
 * Convierte un valor numérico a formato de pesos colombianos (COP).
 */
fun Double.formatearAMoneda(): String {
    val formato = NumberFormat.getCurrencyInstance(Locale("es", "CO")).apply {
        maximumFractionDigits = 0
    }
    return formato.format(this)
}

fun Int.formatearAMoneda(): String = this.toDouble().formatearAMoneda()

/**
 * Convierte un valor numérico a formato de moneda sin el símbolo $.
 */
fun Double.formatearSinSimbolo(): String {
    val formatted = this.formatearAMoneda()
    return formatted.replace("$", "").replace("\u00A0", "").trim()
}

fun Int.formatearSinSimbolo(): String = this.toDouble().formatearSinSimbolo()

/**
 * Extrae solo los números de un string para obtener el valor numérico.
 */
fun String.extraerMontoNumerico(): Double {
    if (this.isBlank()) return 0.0
    val soloNumeros = this.replace(Regex("[^\\d]"), "")
    return soloNumeros.toDoubleOrNull() ?: 0.0
}
