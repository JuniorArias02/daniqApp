package com.juniordev.daniq.features.inicio.domain.usecases

import com.juniordev.daniq.features.bolsillos.domain.repository.BolsilloRepository
import com.juniordev.daniq.features.inicio.domain.model.GastoDomainModel
import com.juniordev.daniq.features.inicio.domain.repository.GastoRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class SaldoInsuficienteException(mensaje: String) : Exception(mensaje)

class RegistrarGastoUseCase @Inject constructor(
    private val gastoRepository: GastoRepository,
    private val bolsilloRepository: BolsilloRepository
) {
    suspend operator fun invoke(gasto: GastoDomainModel): Result<Unit> {
        gasto.bolsilloId?.let { id ->
            val bolsillo = bolsilloRepository.obtenerBolsilloPorId(id).first()
            if (bolsillo == null || bolsillo.saldoActual < gasto.monto) {
                return Result.failure(SaldoInsuficienteException("No tienes saldo suficiente en este bolsillo de reserva."))
            }
        }
        
        return try {
            gastoRepository.registrarGasto(gasto)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
