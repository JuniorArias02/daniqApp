package com.juniordev.daniq.features.perfil.domain.usecases

import com.juniordev.daniq.core.database.repository.UsuarioRepository
import com.juniordev.daniq.features.perfil.domain.mapper.toEntity
import com.juniordev.daniq.features.perfil.domain.model.UsuarioUI
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class ActualizarPerfilUseCase @Inject constructor(
    private val usuarioRepo: UsuarioRepository
) {
    suspend operator fun invoke(usuarioUI: UsuarioUI) {
        val currentEntity = usuarioRepo.obtenerUsuario().firstOrNull()
        val updatedEntity = usuarioUI.toEntity(createdAt = currentEntity?.createdAt)
        usuarioRepo.actualizarUsuario(updatedEntity)
    }
}
