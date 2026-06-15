package com.juniordev.daniq.features.inicio.domain.model

import com.juniordev.daniq.features.bolsillos.domain.model.BolsilloUI
import com.juniordev.daniq.features.categorias.domain.model.CategoriaUI

data class InicioEstado(
    val nombreUsuario: String = "Usuario",
    val fotoPerfil: String? = null,
    val saldoTotal: Int = 0,
    val ingresosTotales: Int = 0,
    val gastosTotales: Int = 0,
    val movimientosRecientes: List<MovimientoUI> = emptyList(),
    val bolsillos: List<BolsilloUI> = emptyList(),
    val categorias: List<CategoriaUI> = emptyList()
)
