package com.juniordev.daniq.features.inicio.domain.mapper

import com.juniordev.daniq.core.database.entities.GastoEntity
import com.juniordev.daniq.core.database.entities.IngresoEntity
import com.juniordev.daniq.features.inicio.domain.model.MovimientoUI

fun IngresoEntity.toUI(): MovimientoUI {
    return MovimientoUI(
        id = this.id,
        monto = this.monto,
        descripcion = this.descripcion ?: "Ingreso",
        fecha = this.fecha,
        tipo = "INGRESO",
        categoriaNombre = "Ingreso",
        categoriaColor = null,
        categoriaIcono = null
    )
}

fun GastoEntity.toUI(categoriaNombre: String? = null, categoriaColor: String? = null, categoriaIcono: String? = null): MovimientoUI {
    return MovimientoUI(
        id = this.id,
        monto = this.monto,
        descripcion = this.descripcion ?: "Gasto",
        fecha = this.fecha,
        tipo = "GASTO",
        categoriaNombre = categoriaNombre ?: "Sin categoría",
        categoriaColor = categoriaColor,
        categoriaIcono = categoriaIcono,
        categoriaId = this.categoriaId,
        bolsilloId = this.bolsilloId
    )
}
