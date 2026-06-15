package com.juniordev.daniq.features.movimientos.domain.usecases

import com.juniordev.daniq.core.database.dao.GastoDao
import com.juniordev.daniq.core.database.dao.IngresoDao
import com.juniordev.daniq.features.movimientos.domain.mapper.toUI
import com.juniordev.daniq.features.movimientos.domain.model.MovimientoUI
import com.juniordev.daniq.features.movimientos.domain.model.TipoMovimiento
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

class ObtenerMovimientosUseCase @Inject constructor(
    private val gastoDao: GastoDao,
    private val ingresoDao: IngresoDao
) {
    operator fun invoke(): Flow<List<MovimientoUI>> {
        return combine(
            gastoDao.obtenerGastosDetallados(),
            ingresoDao.obtenerTodosLosIngresos()
        ) { gastosDetallados, ingresos ->
            val listaGastos = gastosDetallados.map { detallado ->
                MovimientoUI(
                    id = detallado.gasto.id,
                    monto = detallado.gasto.monto,
                    descripcion = detallado.gasto.descripcion ?: "Gasto",
                    fecha = detallado.gasto.fecha,
                    tipo = TipoMovimiento.GASTO,
                    categoriaId = detallado.gasto.categoriaId,
                    categoriaNombre = detallado.categoriaNombre,
                    categoriaColor = detallado.categoriaColor?.let { androidx.compose.ui.graphics.Color(android.graphics.Color.parseColor(it)) },
                    bolsilloId = detallado.gasto.bolsilloId,
                    bolsilloNombre = detallado.bolsilloNombre,
                    bolsilloColor = detallado.bolsilloColor?.let { androidx.compose.ui.graphics.Color(android.graphics.Color.parseColor(it)) }
                )
            }
            
            val listaIngresos = ingresos.map { it.toUI() }
            
            (listaGastos + listaIngresos).sortedByDescending { it.fecha }
        }
    }
}
