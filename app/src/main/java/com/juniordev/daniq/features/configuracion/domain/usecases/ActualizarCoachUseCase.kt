package com.juniordev.daniq.features.configuracion.domain.usecases

import com.juniordev.daniq.features.configuracion.domain.repository.ConfiguracionRepository
import javax.inject.Inject

class ActualizarCoachUseCase @Inject constructor(
    private val repository: ConfiguracionRepository
) {
    suspend operator fun invoke(habilitado: Boolean) {
        repository.actualizarCoach(habilitado)
    }
}
