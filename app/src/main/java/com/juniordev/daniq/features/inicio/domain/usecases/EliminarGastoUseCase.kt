package com.juniordev.daniq.features.inicio.domain.usecases

import com.juniordev.daniq.core.database.entities.GastoEntity
import com.juniordev.daniq.core.database.repository.MovimientoRepository

import javax.inject.Inject

class EliminarGastoUseCase @Inject constructor(private val movimientoRepo: MovimientoRepository) {
    suspend operator fun invoke(id: Int) {
        movimientoRepo.eliminarGasto(id)
    }
}
