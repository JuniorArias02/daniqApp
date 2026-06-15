package com.juniordev.daniq.features.perfil.domain.usecases

import com.juniordev.daniq.core.database.repository.UsuarioRepository
import com.juniordev.daniq.features.perfil.domain.mapper.toUI
import com.juniordev.daniq.features.perfil.domain.model.UsuarioUI
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ObtenerUsuarioPerfilUseCase @Inject constructor(
    private val usuarioRepo: UsuarioRepository
) {
    operator fun invoke(): Flow<UsuarioUI?> = usuarioRepo.obtenerUsuario().map { it?.toUI() }
}
