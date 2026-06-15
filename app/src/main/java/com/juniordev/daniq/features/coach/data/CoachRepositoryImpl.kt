package com.juniordev.daniq.features.coach.data

import com.juniordev.daniq.core.database.dao.BolsilloDao
import com.juniordev.daniq.core.database.dao.GastoDao
import com.juniordev.daniq.core.database.dao.IngresoDao
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.repository.CoachRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import java.util.Calendar
import javax.inject.Inject

class CoachRepositoryImpl @Inject constructor(
    private val bolsilloDao: BolsilloDao,
    private val gastoDao: GastoDao,
    private val ingresoDao: IngresoDao,
) : CoachRepository {
    override fun obtenerContextoFinanciero(): Flow<ContextoFinanciero> {
        return combine(
            bolsilloDao.obtenerTodosLosBolsillosConTotal(),
            gastoDao.obtenerTodosLosGastos(),
            ingresoDao.obtenerTotalIngresos()
        ) { bolsillosConTotal, listaGastos, totalIngreso ->

            // Saldo total = Total calculado en bolsillos (el saldo_actual ya lo es)
            val saldoTotalBolsillos = bolsillosConTotal.sumOf { it.totalCalculado ?: 0 }
            
            val gastosMes = listaGastos.sumOf { it.monto }
            val ingresosMes = totalIngreso ?: 0
            val ultimosMontos = listaGastos.take(5).map { it.monto }
            val calendar = Calendar.getInstance()
            val diaSemana = calendar.get(Calendar.DAY_OF_WEEK)
            val diasRestantes = calcularDiasRestantes()

            ContextoFinanciero(
                saldoTotal = saldoTotalBolsillos,
                ingresosDelMes = ingresosMes,
                gastosDelMes = gastosMes,
                porcentajeGastos = if (ingresosMes > 0) (gastosMes.toFloat() / ingresosMes.toFloat()) else 0f,
                ultimosGastos = ultimosMontos,
                diaRestanteMes = diasRestantes,
                gastoMasAlto = listaGastos.maxOfOrNull { it.monto } ?: 0,
                totalMovimientosMes = listaGastos.size,
                promedioGastoDiario = if (listaGastos.isNotEmpty()) gastosMes / 30 else 0,
                llevaDiasSinRegistrar = false,
                esFinDeMes = diasRestantes <= 3,
                esFinDeSemana = diaSemana == Calendar.SATURDAY || diaSemana == Calendar.SUNDAY
            )
        }
    }
    private fun calcularDiasRestantes(): Int {
        val calendar = Calendar.getInstance()
        val totalDias = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
        val diaActual = calendar.get(Calendar.DAY_OF_MONTH)
        return totalDias - diaActual
    }
}
