package com.juniordev.daniq.features.configuracion.domain.model

enum class TipoSeguridad(val descripcion: String) {
    NINGUNO("Ninguna"),
    PIN("PIN"),
    CONTRASENA("Contraseña"),
    PATRON("Patrón")
}
