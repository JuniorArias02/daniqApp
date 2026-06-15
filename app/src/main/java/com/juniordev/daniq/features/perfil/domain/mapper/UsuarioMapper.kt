package com.juniordev.daniq.features.perfil.domain.mapper

import com.juniordev.daniq.core.database.entities.UsuarioEntity
import com.juniordev.daniq.features.perfil.domain.model.UsuarioUI

fun UsuarioEntity.toUI(): UsuarioUI {
    return UsuarioUI(
        id = this.id,
        nombre = this.nombre,
        correo = this.correo ?: "",
        telefono = this.telefono ?: "",
        fotoPerfil = this.fotoPerfil
    )
}

fun UsuarioUI.toEntity(createdAt: Long? = null): UsuarioEntity {
    return UsuarioEntity(
        id = this.id,
        nombre = this.nombre,
        correo = this.correo,
        telefono = this.telefono,
        fotoPerfil = this.fotoPerfil,
        createdAt = createdAt
    )
}
