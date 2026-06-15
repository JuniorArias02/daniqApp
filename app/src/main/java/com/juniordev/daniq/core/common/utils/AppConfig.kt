package com.juniordev.daniq.core.common.utils

/**
 * Configuración global de la aplicación.
 * Centraliza datos que cambian con cada versión.
 */
object AppConfig {
    const val VERSION = "0.1"
    const val EDICION = "Daniq"
    
    val versionCompleta: String
        get() = "$VERSION - $EDICION"
}
