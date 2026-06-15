package com.juniordev.daniq.features.configuracion.domain.usecases

import com.juniordev.daniq.features.configuracion.domain.model.TipoSeguridad
import com.juniordev.daniq.features.configuracion.domain.repository.ConfiguracionRepository
import javax.inject.Inject

class ActualizarTipoSeguridadUseCase @Inject constructor(
    private val repository: ConfiguracionRepository
) {
    suspend operator fun invoke(tipo: TipoSeguridad, credencial: String?) {
        repository.actualizarSeguridad(tipo.name.lowercase(), credencial)
    }
}
