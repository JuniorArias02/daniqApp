package com.juniordev.daniq.core.database.repository.impl

import com.juniordev.daniq.core.database.dao.UsuarioDao
import com.juniordev.daniq.core.database.entities.UsuarioEntity
import com.juniordev.daniq.core.database.repository.UsuarioRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UsuarioRepositoryImpl @Inject constructor(
    private val usuarioDao: UsuarioDao
) : UsuarioRepository {
    
    override fun obtenerUsuario(): Flow<UsuarioEntity?> = usuarioDao.obtenerUsuario()

    override suspend fun insertarUsuario(usuario: UsuarioEntity) {
        usuarioDao.insertarUsuario(usuario)
    }

    override suspend fun actualizarUsuario(usuario: UsuarioEntity) {
        usuarioDao.actualizarUsuario(usuario)
    }

    override suspend fun guardarUsuario(usuario: UsuarioEntity) {
        usuarioDao.insertarUsuario(usuario)
    }
}
