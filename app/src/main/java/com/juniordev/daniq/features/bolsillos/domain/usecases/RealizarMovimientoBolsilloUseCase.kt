package com.juniordev.daniq.features.bolsillos.domain.usecases

import com.juniordev.daniq.features.bolsillos.domain.repository.BolsilloRepository
import com.juniordev.daniq.features.inicio.domain.usecases.SaldoInsuficienteException
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class BolsilloCompletadoException(mensaje: String) : Exception(mensaje)

data class MovimientoResultado(
    val metaAlcanzada: Boolean = false
)

class RealizarMovimientoBolsilloUseCase @Inject constructor(
    private val repository: BolsilloRepository
) {
    suspend operator fun invoke(
        bolsilloId: Int,
        monto: Int,
        descripcion: String,
        tipo: String // "APORTE" o "RETIRO"
    ): Result<MovimientoResultado> {
        return try {
            val bolsilloAntes = repository.obtenerBolsilloPorId(bolsilloId).first() 
                ?: return Result.failure(Exception("Bolsillo no encontrado"))

            if (tipo == "RETIRO") {
                if (bolsilloAntes.saldoActual < monto) {
                    return Result.failure(SaldoInsuficienteException("No tienes suficiente dinero en esta meta para realizar el retiro."))
                }
            } else if (tipo == "APORTE") {
                if (bolsilloAntes.completado) {
                    return Result.failure(BolsilloCompletadoException("Esta meta ya ha sido completada. No puedes añadir más aportes."))
                }
            }
            
            repository.registrarMovimiento(bolsilloId, monto, descripcion, tipo)
            
            // Verificamos si después del aporte se completó
            val bolsilloDespues = repository.obtenerBolsilloPorId(bolsilloId).first()
            val seAcabaDeCompletar = tipo == "APORTE" && 
                                   bolsilloDespues?.completado == true && 
                                   !bolsilloAntes.completado

            Result.success(MovimientoResultado(metaAlcanzada = seAcabaDeCompletar))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
