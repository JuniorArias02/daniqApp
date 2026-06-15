package com.juniordev.daniq.features.analisis_avanzado.domain.usecases

import com.juniordev.daniq.core.database.dao.BolsilloDao
import com.juniordev.daniq.core.database.dao.GastoDao
import com.juniordev.daniq.core.database.dao.IngresoDao
import com.juniordev.daniq.features.analisis_avanzado.domain.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

class ObtenerAnalisisAvanzadoUseCase @Inject constructor(
    private val bolsilloDao: BolsilloDao,
    private val gastoDao: GastoDao,
    private val ingresoDao: IngresoDao
) {
    operator fun invoke(): Flow<AnalisisAvanzadoUI> {
        return combine(
            bolsilloDao.obtenerTodosLosBolsillosConTotal(),
            gastoDao.obtenerGastosDetallados(),
            ingresoDao.obtenerTodosLosIngresos()
        ) { bolsillos, todosLosGastos, ingresos ->
            
            val calendar = Calendar.getInstance()
            val mesActual = calendar.get(Calendar.MONTH)
            val añoActual = calendar.get(Calendar.YEAR)

            // Filtramos gastos: Reales vs Aportes a Bolsillo
            val gastosMesActual = todosLosGastos.filter {
                val cal = Calendar.getInstance().apply { timeInMillis = it.gasto.fecha }
                cal.get(Calendar.MONTH) == mesActual && cal.get(Calendar.YEAR) == añoActual
            }

            val gastosRealesMes = gastosMesActual.filter { it.gasto.tipoTransaccion == "GASTO_REAL" }
            
            val ingresosMesActual = ingresos.filter {
                val cal = Calendar.getInstance().apply { timeInMillis = it.createdAt ?: 0L }
                cal.get(Calendar.MONTH) == mesActual && cal.get(Calendar.YEAR) == añoActual
            }.sumOf { it.monto }

            val totalGastadoReales = gastosRealesMes.sumOf { it.gasto.monto }

            // 1. Pulso Financiero
            val saldoTotalBolsillos = bolsillos.sumOf { it.totalCalculado ?: 0 }
            val disponibleReal = ingresosMesActual - totalGastadoReales - saldoTotalBolsillos

            val pulso = PulsoFinancieroUI(
                totalIngresado = ingresosMesActual,
                totalGastado = totalGastadoReales,
                disponibleReal = disponibleReal
            )

            // 2. Gráfico de Dona
            val categoriasDona = gastosRealesMes.groupBy { it.categoriaNombre ?: "Otros" }
                .map { (nombre, lista) ->
                    val monto = lista.sumOf { it.gasto.monto }
                    GastoCategoriaDetalleUI(
                        nombre = nombre,
                        monto = monto,
                        porcentaje = if (totalGastadoReales > 0) (monto.toFloat() / totalGastadoReales.toFloat()) else 0f,
                        color = lista.firstOrNull()?.categoriaColor ?: "#808080"
                    )
                }.sortedByDescending { it.monto }

            val graficoDona = GraficoDonaUI(
                totalGastado = totalGastadoReales,
                categorias = categoriasDona
            )

            // 3. Termómetro de Bolsillos
            val termometros = bolsillos.map { b ->
                val saldoActual = b.totalCalculado ?: 0
                val metaTotal = b.bolsillo.metaMonto ?: 0

                TermometroBolsilloUI(
                    id = b.bolsillo.id,
                    nombre = b.bolsillo.nombre,
                    color = b.bolsillo.color ?: "#448AFF",
                    saldoActual = saldoActual,
                    metaTotal = metaTotal,
                    progreso = if (metaTotal > 0) (saldoActual.toFloat() / metaTotal.toFloat()).coerceIn(0f, 1f) else 0f,
                    items = emptyList()
                )
            }

            // 4. Balance de Barras (Últimos 7 días)
            val balanceBarras = (0..6).reversed().map { i ->
                val cal = Calendar.getInstance()
                cal.add(Calendar.DAY_OF_YEAR, -i)
                val dia = cal.get(Calendar.DAY_OF_YEAR)
                val año = cal.get(Calendar.YEAR)
                val sdf = SimpleDateFormat("EEE", Locale.getDefault())
                
                val ingDia = ingresos.filter {
                    val c = Calendar.getInstance().apply { timeInMillis = it.createdAt ?: 0L }
                    c.get(Calendar.DAY_OF_YEAR) == dia && c.get(Calendar.YEAR) == año
                }.sumOf { it.monto }

                val gasDia = todosLosGastos.filter {
                    val c = Calendar.getInstance().apply { timeInMillis = it.gasto.fecha }
                    c.get(Calendar.DAY_OF_YEAR) == dia && c.get(Calendar.YEAR) == año
                }.sumOf { it.gasto.monto }

                BalanceDiaUI(
                    etiqueta = sdf.format(cal.time),
                    ingresos = ingDia,
                    gastos = gasDia
                )
            }

            AnalisisAvanzadoUI(
                pulsoFinanciero = pulso,
                graficoDona = graficoDona,
                termometroBolsillos = termometros,
                balanceBarras = balanceBarras
            )
        }
    }
}
