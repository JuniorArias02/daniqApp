package com.juniordev.daniq.features.configuracion.domain.model

data class ConfiguracionUI(
    val tipoSeguridadActual: TipoSeguridad,
    val seguridadActivada: Boolean,
    val biometriaHabilitada: Boolean,
    val coachHabilitado: Boolean = true,
    val credencialActual: String? = null
)
