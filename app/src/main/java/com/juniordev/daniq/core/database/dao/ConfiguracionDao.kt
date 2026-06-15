package com.juniordev.daniq.core.database.dao

import androidx.room.*
import com.juniordev.daniq.core.database.entities.ConfiguracionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ConfiguracionDao {

    @Query("SELECT * FROM configuracion WHERE id = 1")
    fun obtenerConfiguracion(): Flow<ConfiguracionEntity?>

    @Query("SELECT * FROM configuracion WHERE id = 1")
    suspend fun obtenerConfiguracionSnapshot(): ConfiguracionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun actualizarConfiguracion(configuracion: ConfiguracionEntity)

    @Query("UPDATE configuracion SET tipo_seguridad = :tipo, credencial_seguridad = :credencial, updated_at = :fecha WHERE id = 1")
    suspend fun actualizarSeguridad(tipo: String, credencial: String?, fecha: Long)

    @Query("UPDATE configuracion SET usa_biometria = :habilitada, updated_at = :fecha WHERE id = 1")
    suspend fun actualizarBiometria(habilitada: Boolean, fecha: Long)
}
