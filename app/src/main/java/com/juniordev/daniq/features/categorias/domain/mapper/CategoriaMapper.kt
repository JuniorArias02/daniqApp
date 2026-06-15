package com.juniordev.daniq.features.categorias.domain.mapper

import com.juniordev.daniq.core.database.entities.CategoriaEntity
import com.juniordev.daniq.features.categorias.domain.model.CategoriaUI

fun CategoriaEntity.toUI(): CategoriaUI {
    return CategoriaUI(
        id = this.id,
        nombre = this.nombre,
        icono = this.icono,
        color = this.color
    )
}

fun CategoriaUI.toEntity(): CategoriaEntity {
    return CategoriaEntity(
        id = this.id,
        nombre = this.nombre,
        icono = this.icono,
        color = this.color
    )
}
