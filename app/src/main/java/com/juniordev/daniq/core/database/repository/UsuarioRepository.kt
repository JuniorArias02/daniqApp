package com.juniordev.daniq.core.database.repository

import com.juniordev.daniq.core.database.entities.UsuarioEntity
import kotlinx.coroutines.flow.Flow

interface UsuarioRepository {
    fun obtenerUsuario(): Flow<UsuarioEntity?>
    suspend fun insertarUsuario(usuario: UsuarioEntity)
    suspend fun actualizarUsuario(usuario: UsuarioEntity)
    suspend fun guardarUsuario(usuario: UsuarioEntity)
}
