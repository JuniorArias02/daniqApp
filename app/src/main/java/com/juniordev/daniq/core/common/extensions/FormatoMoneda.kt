package com.juniordev.daniq.core.common.extensions

import java.text.NumberFormat
import java.util.Locale

/**
 * Formatea un entero como moneda de Pesos Colombianos (COP).
 * Ejemplo: 15000 -> "$ 15.000"
 */
fun Int.aMoneda(): String {
    val formato = NumberFormat.getCurrencyInstance(Locale("es", "CO"))
    formato.maximumFractionDigits = 0
    return formato.format(this)
}
