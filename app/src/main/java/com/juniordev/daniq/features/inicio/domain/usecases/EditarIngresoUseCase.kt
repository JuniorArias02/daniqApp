package com.juniordev.daniq.features.inicio.domain.usecases

import com.juniordev.daniq.core.database.entities.IngresoEntity
import com.juniordev.daniq.core.database.repository.MovimientoRepository

class EditarIngresoUseCase(private val movimientoRepo: MovimientoRepository) {
    suspend operator fun invoke(ingreso: IngresoEntity) {
        movimientoRepo.insertarIngreso(ingreso)
    }
}
