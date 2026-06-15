package com.juniordev.daniq.features.bolsillos.domain.usecases

import com.juniordev.daniq.features.bolsillos.domain.repository.BolsilloRepository
import javax.inject.Inject

class EliminarBolsilloUseCase @Inject constructor(
    private val bolsilloRepo: BolsilloRepository
) {
    suspend operator fun invoke(id: Int) {
        bolsilloRepo.eliminarBolsillo(id)
    }
}
