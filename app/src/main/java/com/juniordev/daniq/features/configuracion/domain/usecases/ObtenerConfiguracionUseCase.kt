package com.juniordev.daniq.features.configuracion.domain.usecases

import com.juniordev.daniq.features.configuracion.domain.mapper.toUI
import com.juniordev.daniq.features.configuracion.domain.model.ConfiguracionUI
import com.juniordev.daniq.features.configuracion.domain.model.TipoSeguridad
import com.juniordev.daniq.features.configuracion.domain.repository.ConfiguracionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ObtenerConfiguracionUseCase @Inject constructor(
    private val repository: ConfiguracionRepository
) {
    operator fun invoke(): Flow<ConfiguracionUI> {
        return repository.obtenerConfiguracion().map { entity ->
            entity?.toUI() ?: ConfiguracionUI(
                tipoSeguridadActual = TipoSeguridad.NINGUNO,
                seguridadActivada = false,
                biometriaHabilitada = false,
                credencialActual = null
            )
        }
    }
}
