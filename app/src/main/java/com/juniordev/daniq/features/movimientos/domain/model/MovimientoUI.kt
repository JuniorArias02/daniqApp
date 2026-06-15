package com.juniordev.daniq.features.movimientos.domain.model

import androidx.compose.ui.graphics.Color

data class MovimientoUI(
    val id: Int,
    val monto: Int,
    val descripcion: String,
    val fecha: Long,
    val tipo: TipoMovimiento,
    val categoriaId: Int? = null,
    val categoriaNombre: String?,
    val categoriaColor: Color?,
    val bolsilloId: Int? = null,
    val bolsilloNombre: String?,
    val bolsilloColor: Color?
)

enum class TipoMovimiento {
    INGRESO, GASTO
}

data class MovimientosEstado(
    val listaMovimientos: List<MovimientoUI> = emptyList(),
    val estaCargando: Boolean = false
)
