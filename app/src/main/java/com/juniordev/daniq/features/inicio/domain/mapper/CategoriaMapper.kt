package com.juniordev.daniq.features.inicio.domain.mapper

import com.juniordev.daniq.core.database.entities.CategoriaEntity
import com.juniordev.daniq.features.categorias.domain.model.CategoriaUI

fun CategoriaEntity.toUI(): CategoriaUI {
    return CategoriaUI(
        id = id,
        nombre = nombre,
        icono = icono,
        color = color
    )
}

fun CategoriaUI.toEntity(): CategoriaEntity {
    return CategoriaEntity(
        id = id,
        nombre = nombre,
        icono = icono,
        color = color
    )
}
