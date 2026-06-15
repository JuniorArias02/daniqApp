package com.juniordev.daniq.features.analitica.domain.usecases

import com.juniordev.daniq.core.database.repository.MovimientoRepository
import com.juniordev.daniq.features.analitica.domain.mapper.toUI
import com.juniordev.daniq.features.analitica.domain.model.AnaliticaEstado
import com.juniordev.daniq.features.analitica.domain.model.ResumenAhorroHistorico
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

import java.util.Calendar

class ObtenerAnaliticaUseCase @Inject constructor(
    private val movimientoRepo: MovimientoRepository
) {
    operator fun invoke(): Flow<AnaliticaEstado> {
        return combine(
            movimientoRepo.obtenerTodosLosIngresos(),
            movimientoRepo.obtenerTodosLosGastos(),
            movimientoRepo.obtenerGastosPorCategoria(),
            movimientoRepo.obtenerGastosPorBolsillo(),
            movimientoRepo.obtenerResumenAhorroHistorico(1) // TODO: Obtener ID real
        ) { ingresos, gastos, porCategoria, porBolsillo, ahorroHistorico ->
            val calendar = Calendar.getInstance()
            val mesActual = calendar.get(Calendar.MONTH)
            val añoActual = calendar.get(Calendar.YEAR)

            val totalIngresosGlobal = ingresos.sumOf { it.monto }
            val totalGastosGlobal = gastos.filter { it.tipoTransaccion == "GASTO_REAL" }.sumOf { it.monto }
            
            val ingresosMes = ingresos.filter {
                val cal = Calendar.getInstance().apply { timeInMillis = it.createdAt ?: 0L }
                cal.get(Calendar.MONTH) == mesActual && cal.get(Calendar.YEAR) == añoActual
            }.sumOf { it.monto }

            val gastosMes = gastos.filter {
                val cal = Calendar.getInstance().apply { timeInMillis = it.fecha }
                cal.get(Calendar.MONTH) == mesActual && cal.get(Calendar.YEAR) == añoActual
            }

            val totalGastosMes = gastosMes.filter { it.tipoTransaccion == "GASTO_REAL" }.sumOf { it.monto }
            
            // Ahorro del mes: Gastos que son de tipo APORTE_BOLSILLO
            val totalAhorradoMes = gastosMes.filter { it.tipoTransaccion == "APORTE_BOLSILLO" }.sumOf { it.monto }

            val balance = totalIngresosGlobal - totalGastosGlobal
            val ahorroPorcentaje = if (ingresosMes > 0) (totalAhorradoMes.toDouble() / ingresosMes.toDouble()) * 100 else 0.0
            
            AnaliticaEstado(
                totalIngresos = totalIngresosGlobal,
                totalGastos = totalGastosGlobal,
                balanceActual = balance,
                totalAhorradoMes = totalAhorradoMes,
                porcentajeAhorrado = ahorroPorcentaje,
                historialAhorro = ahorroHistorico.map { 
                    ResumenAhorroHistorico(
                        mes = it.mes,
                        ingresos = it.ingresos,
                        gastos = it.gastos,
                        ahorro = it.ahorro
                    )
                },
                gastosPorCategoria = porCategoria.map { it.toUI() },
                gastosPorBolsillo = porBolsillo.map { it.toUI() }
            )
        }
    }
}
