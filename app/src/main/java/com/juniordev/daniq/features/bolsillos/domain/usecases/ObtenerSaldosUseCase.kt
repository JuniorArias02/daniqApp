package com.juniordev.daniq.features.bolsillos.domain.usecases

import com.juniordev.daniq.features.bolsillos.domain.repository.BolsilloRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObtenerSaldosUseCase @Inject constructor(
    private val repository: BolsilloRepository
) {
    fun obtenerSaldoDisponible(): Flow<Int> {
        return repository.obtenerSaldoDisponible()
    }
}
