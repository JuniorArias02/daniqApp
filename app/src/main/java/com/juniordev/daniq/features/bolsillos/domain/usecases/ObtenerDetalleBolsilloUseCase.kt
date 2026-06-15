package com.juniordev.daniq.features.bolsillos.domain.usecases

import com.juniordev.daniq.core.common.extensions.aMoneda
import com.juniordev.daniq.features.bolsillos.domain.repository.BolsilloRepository
import com.juniordev.daniq.features.bolsillos.domain.model.DetalleBolsilloEstado
import com.juniordev.daniq.features.bolsillos.domain.model.MovimientoBolsilloUI
import kotlinx.coroutines.flow.*
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

class ObtenerDetalleBolsilloUseCase @Inject constructor(
    private val bolsilloRepo: BolsilloRepository
) {

    private val dateFormat = SimpleDateFormat("dd MM, yyyy", Locale.getDefault())

    operator fun invoke(bolsilloId: Int): Flow<DetalleBolsilloEstado> {
        val bolsilloFlow = bolsilloRepo.obtenerBolsilloPorId(bolsilloId)
        val movimientoInternoFlow = bolsilloRepo.obtenerMovimientoBolsillo(bolsilloId)
        val gastoFlow = bolsilloRepo.obtenerGastoAsociadoABolsillo(bolsilloId)

        return combine(bolsilloFlow, movimientoInternoFlow, gastoFlow) { bolsillo, interno, gastos ->
            if (bolsillo == null) return@combine DetalleBolsilloEstado()

            val uiInterno = interno.map {
                MovimientoBolsilloUI(
                    id = it.id,
                    montoStr = it.monto.aMoneda(),
                    descripcion = it.descripcion,
                    fechaStr = dateFormat.format(Date(it.fecha)),
                    tipo = it.tipo,
                    esPositivo = it.monto > 0
                )
            }

            val uiGasto = gastos.map {
                MovimientoBolsilloUI(
                    id = it.gasto.id,
                    montoStr = it.gasto.monto.aMoneda(),
                    descripcion = it.gasto.descripcion ?: "Gasto de Bolsillo",
                    fechaStr = dateFormat.format(Date(it.gasto.fecha)),
                    tipo = "GASTO",
                    esPositivo = false
                )
            }

            val todosLosMovimientos = (uiInterno + uiGasto).sortedByDescending { it.id }

            DetalleBolsilloEstado(
                bolsillo = bolsillo,
                totalPresupuestado = bolsillo.metaMonto,
                totalEjecutado = bolsillo.saldoActual,
                progreso = if (bolsillo.metaMonto > 0) {
                    (bolsillo.saldoActual.toFloat() / bolsillo.metaMonto).coerceIn(0f, 1f)
                } else 0f,
                movimientos = todosLosMovimientos
            )
        }
    }
}
