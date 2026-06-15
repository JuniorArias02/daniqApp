package com.juniordev.daniq.features.inicio.domain.model

data class MovimientoUI(
    val id: Int,
    val monto: Int,
    val descripcion: String,
    val fecha: Long,
    val tipo: String, // "INGRESO" o "GASTO"
    val categoriaNombre: String,
    val categoriaColor: String?,
    val categoriaIcono: String?,
    val categoriaId: Int? = null,
    val bolsilloId: Int? = null
)
