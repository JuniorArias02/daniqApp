package com.juniordev.daniq.features.bolsillos.domain.usecases

import com.juniordev.daniq.features.bolsillos.domain.repository.BolsilloRepository
import javax.inject.Inject

class CrearBolsilloUseCase @Inject constructor(
    private val bolsilloRepo: BolsilloRepository
) {
    suspend operator fun invoke(nombre: String, esAhorro: Boolean, meta: Int, color: String, imagen: String?) {
        bolsilloRepo.guardarBolsillo(nombre, color, imagen, meta)
    }
}
