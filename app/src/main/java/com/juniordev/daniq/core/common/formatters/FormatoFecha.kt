package com.juniordev.daniq.core.common.formatters

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatearFecha(timestamp: Long): String {
    val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    return sdf.format(Date(timestamp))
}

fun Long.formatearFechaCorta(): String {
    val sdf = SimpleDateFormat("dd/MM/yy", Locale.getDefault())
    return sdf.format(Date(this))
}
