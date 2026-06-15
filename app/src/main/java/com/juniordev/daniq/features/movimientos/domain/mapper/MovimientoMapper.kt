package com.juniordev.daniq.features.movimientos.domain.mapper

import androidx.compose.ui.graphics.Color
import com.juniordev.daniq.core.database.entities.GastoEntity
import com.juniordev.daniq.core.database.entities.IngresoEntity
import com.juniordev.daniq.core.database.entities.CategoriaEntity
import com.juniordev.daniq.core.database.entities.BolsilloEntity
import com.juniordev.daniq.features.movimientos.domain.model.MovimientoUI
import com.juniordev.daniq.features.movimientos.domain.model.TipoMovimiento

fun IngresoEntity.toUI(): MovimientoUI {
    return MovimientoUI(
        id = id,
        monto = monto,
        descripcion = descripcion ?: "Ingreso",
        fecha = fecha,
        tipo = TipoMovimiento.INGRESO,
        categoriaNombre = null,
        categoriaColor = null,
        bolsilloNombre = null,
        bolsilloColor = null
    )
}

fun GastoEntity.toUI(categoria: CategoriaEntity?, bolsillo: BolsilloEntity?): MovimientoUI {
    return MovimientoUI(
        id = id,
        monto = monto,
        descripcion = descripcion ?: "Gasto",
        fecha = fecha,
        tipo = TipoMovimiento.GASTO,
        categoriaNombre = categoria?.nombre,
        categoriaColor = categoria?.color?.let { Color(android.graphics.Color.parseColor(it)) },
        bolsilloNombre = bolsillo?.nombre,
        bolsilloColor = bolsillo?.color?.let { Color(android.graphics.Color.parseColor(it)) }
    )
}
