package com.juniordev.daniq.features.inicio.domain.usecases

import com.juniordev.daniq.core.database.entities.GastoEntity
import com.juniordev.daniq.core.database.repository.MovimientoRepository

class EditarGastoUseCase(private val movimientoRepo: MovimientoRepository) {
    suspend operator fun invoke(gasto: GastoEntity) {
        movimientoRepo.insertarGasto(gasto)
    }
}
