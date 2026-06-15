package com.juniordev.daniq.features.perfil.domain.model

data class UsuarioUI(
    val id: Int,
    val nombre: String,
    val correo: String,
    val telefono: String,
    val fotoPerfil: String?
)
