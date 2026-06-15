package com.juniordev.daniq.features.configuracion.data

import android.content.Context
import com.juniordev.daniq.core.common.storage.borrarTodosLosArchivos
import com.juniordev.daniq.core.database.AppDatabase
import com.juniordev.daniq.core.database.dao.ConfiguracionDao
import com.juniordev.daniq.core.database.entities.ConfiguracionEntity
import com.juniordev.daniq.features.configuracion.domain.repository.ConfiguracionRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ConfiguracionRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val database: AppDatabase,
    private val configuracionDao: ConfiguracionDao
) : ConfiguracionRepository {

    override fun obtenerConfiguracion(): Flow<ConfiguracionEntity?> {
        return configuracionDao.obtenerConfiguracion()
    }

    override suspend fun actualizarSeguridad(tipo: String, credencial: String?) {
        // Obtenemos la configuración actual o creamos una por defecto si no existe
        val actual = configuracionDao.obtenerConfiguracionSnapshot() ?: ConfiguracionEntity(
            id = 1,
            usuarioId = 1,
            tipoSeguridad = "ninguno",
            credencialSeguridad = null,
            usaBiometria = 0,
            usaCoach = 1,
            updatedAt = System.currentTimeMillis()
        )
        
        val nueva = actual.copy(
            tipoSeguridad = tipo,
            credencialSeguridad = credencial,
            updatedAt = System.currentTimeMillis()
        )
        configuracionDao.actualizarConfiguracion(nueva)
    }

    override suspend fun actualizarBiometria(habilitada: Boolean) {
        val actual = configuracionDao.obtenerConfiguracionSnapshot() ?: ConfiguracionEntity(
            id = 1,
            usuarioId = 1,
            tipoSeguridad = "ninguno",
            credencialSeguridad = null,
            usaBiometria = 0,
            usaCoach = 1,
            updatedAt = System.currentTimeMillis()
        )

        val nueva = actual.copy(
            usaBiometria = if (habilitada) 1 else 0,
            updatedAt = System.currentTimeMillis()
        )
        configuracionDao.actualizarConfiguracion(nueva)
    }

    override suspend fun actualizarCoach(habilitado: Boolean) {
        val actual = configuracionDao.obtenerConfiguracionSnapshot() ?: ConfiguracionEntity(
            id = 1,
            usuarioId = 1,
            tipoSeguridad = "ninguno",
            credencialSeguridad = null,
            usaBiometria = 0,
            usaCoach = 1,
            updatedAt = System.currentTimeMillis()
        )

        val nueva = actual.copy(
            usaCoach = if (habilitado) 1 else 0,
            updatedAt = System.currentTimeMillis()
        )
        configuracionDao.actualizarConfiguracion(nueva)
    }

    override suspend fun eliminarTodosLosDatos() = withContext(Dispatchers.IO) {
        // Ejecutamos el borrado manual de las tablas transaccionales
        database.runInTransaction {
            database.openHelper.writableDatabase.apply {
                execSQL("DELETE FROM ingresos")
                execSQL("DELETE FROM gastos")
                execSQL("DELETE FROM movimientos_bolsillo")
                execSQL("DELETE FROM bolsillos")
                execSQL("DELETE FROM presupuestos_mensuales")
                execSQL("DELETE FROM notificacion_logs")
            }
        }
        
        // Limpiamos los archivos (imágenes de bolsillos, etc.)
        borrarTodosLosArchivos(context)
        
        // Resetear configuración a valores de fábrica pero manteniendo al usuario
        configuracionDao.actualizarConfiguracion(
            ConfiguracionEntity(
                id = 1,
                usuarioId = 1,
                tipoSeguridad = "ninguno",
                credencialSeguridad = null,
                usaBiometria = 0,
                usaCoach = 1,
                updatedAt = System.currentTimeMillis()
            )
        )
    }
}
