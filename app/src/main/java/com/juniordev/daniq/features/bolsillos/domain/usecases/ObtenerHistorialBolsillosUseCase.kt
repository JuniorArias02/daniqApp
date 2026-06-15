package com.juniordev.daniq.features.bolsillos.domain.usecases

import com.juniordev.daniq.features.bolsillos.domain.mapper.toUI
import com.juniordev.daniq.features.bolsillos.domain.model.BolsilloUI
import com.juniordev.daniq.features.bolsillos.domain.repository.BolsilloRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ObtenerHistorialBolsillosUseCase @Inject constructor(
    private val repository: BolsilloRepository
) {
    operator fun invoke(): Flow<List<BolsilloUI>> {
        return repository.obtenerHistorialBolsillos().map { list ->
            list.map { it.toUI() }
        }
    }
}
