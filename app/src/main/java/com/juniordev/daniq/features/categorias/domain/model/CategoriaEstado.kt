package com.juniordev.daniq.features.categorias.domain.model

import com.juniordev.daniq.features.categorias.domain.model.CategoriaUI

data class CategoriaEstado(
    val listaCategorias: List<CategoriaUI> = emptyList(),
    val cargando: Boolean = false
)
