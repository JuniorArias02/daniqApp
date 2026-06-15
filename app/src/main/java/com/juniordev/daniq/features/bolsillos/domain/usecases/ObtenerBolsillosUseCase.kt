package com.juniordev.daniq.features.bolsillos.domain.usecases

import com.juniordev.daniq.features.bolsillos.domain.repository.BolsilloRepository
import com.juniordev.daniq.features.bolsillos.domain.mapper.toUIList
import com.juniordev.daniq.features.bolsillos.domain.model.BolsillosEstado
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ObtenerBolsillosUseCase @Inject constructor(
    private val bolsilloRepo: BolsilloRepository
) {
    operator fun invoke(): Flow<BolsillosEstado> {
        return bolsilloRepo.obtenerBolsillosActivos().map { list ->
            BolsillosEstado(listaBolsillos = list.toUIList())
        }
    }
}
