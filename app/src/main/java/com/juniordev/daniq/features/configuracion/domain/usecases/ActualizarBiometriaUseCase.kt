package com.juniordev.daniq.features.configuracion.domain.usecases

import com.juniordev.daniq.features.configuracion.domain.repository.ConfiguracionRepository
import javax.inject.Inject

class ActualizarBiometriaUseCase @Inject constructor(
    private val repository: ConfiguracionRepository
) {
    suspend operator fun invoke(habilitada: Boolean) {
        repository.actualizarBiometria(habilitada)
    }
}
