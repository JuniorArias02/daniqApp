package com.juniordev.daniq.features.inicio.domain.usecases

import com.juniordev.daniq.core.database.dao.UsuarioDao
import com.juniordev.daniq.core.database.entities.IngresoEntity
import com.juniordev.daniq.core.database.repository.MovimientoRepository
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class RegistrarIngresoUseCase @Inject constructor(
    private val usuarioDao: UsuarioDao,
    private val movimientoRepo: MovimientoRepository
) {
    suspend operator fun invoke(
        monto: Int,
        descripcion: String,
        id: Int = 0,
        fecha: Long = System.currentTimeMillis()
    ) {
        val usuario = usuarioDao.obtenerUsuario().firstOrNull()
        if (usuario != null) {
            val nuevoIngreso = IngresoEntity(
                id = id,
                usuarioId = usuario.id,
                monto = monto,
                descripcion = descripcion,
                fecha = fecha,
                createdAt = if (id == 0) System.currentTimeMillis() else null
            )
            movimientoRepo.insertarIngreso(nuevoIngreso)
        }
    }
}
