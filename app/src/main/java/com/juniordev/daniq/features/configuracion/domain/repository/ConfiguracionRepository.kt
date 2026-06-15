package com.juniordev.daniq.features.configuracion.domain.repository

import com.juniordev.daniq.core.database.entities.ConfiguracionEntity
import kotlinx.coroutines.flow.Flow

interface ConfiguracionRepository {
    fun obtenerConfiguracion(): Flow<ConfiguracionEntity?>
    suspend fun actualizarSeguridad(tipo: String, credencial: String?)
    suspend fun actualizarBiometria(habilitada: Boolean)
    suspend fun actualizarCoach(habilitado: Boolean)
    suspend fun eliminarTodosLosDatos()
}
