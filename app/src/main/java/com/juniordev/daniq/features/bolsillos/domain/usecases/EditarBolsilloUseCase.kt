package com.juniordev.daniq.features.bolsillos.domain.usecases

import com.juniordev.daniq.features.bolsillos.domain.repository.BolsilloRepository
import javax.inject.Inject

class EditarBolsilloUseCase @Inject constructor(
    private val bolsilloRepo: BolsilloRepository
) {
    suspend operator fun invoke(id: Int, nombre: String, color: String, imagen: String?, metaMonto: Int) {
        bolsilloRepo.editarBolsillo(id, nombre, color, imagen, metaMonto)
    }
}
