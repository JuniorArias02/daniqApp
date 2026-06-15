package com.juniordev.daniq.features.configuracion.domain.mapper

import com.juniordev.daniq.core.database.entities.ConfiguracionEntity
import com.juniordev.daniq.features.configuracion.domain.model.ConfiguracionUI
import com.juniordev.daniq.features.configuracion.domain.model.TipoSeguridad

fun ConfiguracionEntity.toUI(): ConfiguracionUI {
    val tipo = try {
        TipoSeguridad.valueOf(this.tipoSeguridad.uppercase())
    } catch (e: Exception) {
        TipoSeguridad.NINGUNO
    }

    return ConfiguracionUI(
        tipoSeguridadActual = tipo,
        seguridadActivada = tipo != TipoSeguridad.NINGUNO,
        biometriaHabilitada = this.usaBiometria == 1,
        coachHabilitado = this.usaCoach == 1,
        credencialActual = this.credencialSeguridad
    )
}
