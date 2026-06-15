package com.juniordev.daniq.features.inicio.domain.model

data class GastoDomainModel(
    val id: Int = 0,
    val usuarioId: Int?,
    val categoriaId: Int,
    val bolsilloId: Int? = null,
    val monto: Int,
    val descripcion: String?,
    val fecha: Long,
    val tipoTransaccion: String = "GASTO_REAL"
)
