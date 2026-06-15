package com.juniordev.daniq.core.database.dao

import androidx.room.*
import com.juniordev.daniq.core.database.entities.IngresoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface IngresoDao {
    @Query("SELECT * FROM ingresos WHERE deleted_at IS NULL ORDER BY created_at DESC")
    fun obtenerTodosLosIngresos(): Flow<List<IngresoEntity>>

    @Query("SELECT SUM(monto) FROM ingresos WHERE deleted_at IS NULL")
    fun obtenerTotalIngresos(): Flow<Int?>

    @Upsert
    suspend fun insertarIngreso(ingreso: IngresoEntity)

    @Query("UPDATE ingresos SET deleted_at = :fecha WHERE id = :id")
    suspend fun softDeleteIngreso(id: Int, fecha: Long = System.currentTimeMillis())

    @Query("DELETE FROM ingresos WHERE id = :id")
    suspend fun eliminarIngreso(id: Int)

    @Query("""
        SELECT 
            strftime('%Y-%m', datetime(i.fecha/1000, 'unixepoch')) AS mes,
            CAST(IFNULL(SUM(i.monto), 0) AS INTEGER) AS ingresos,
            (
                SELECT CAST(IFNULL(SUM(g.monto), 0) AS INTEGER)
                FROM gastos g 
                WHERE g.usuario_id = i.usuario_id 
                  AND g.deleted_at IS NULL
                  AND g.tipo_transaccion = 'GASTO_REAL'
                  AND strftime('%Y-%m', datetime(g.fecha/1000, 'unixepoch')) = strftime('%Y-%m', datetime(i.fecha/1000, 'unixepoch'))
            ) AS gastos,
            CAST(IFNULL(SUM(i.monto), 0) - (
                SELECT IFNULL(SUM(g.monto), 0) 
                FROM gastos g 
                WHERE g.usuario_id = i.usuario_id 
                  AND g.deleted_at IS NULL
                  AND g.tipo_transaccion = 'GASTO_REAL'
                  AND strftime('%Y-%m', datetime(g.fecha/1000, 'unixepoch')) = strftime('%Y-%m', datetime(i.fecha/1000, 'unixepoch'))
            ) AS INTEGER) AS ahorro
        FROM ingresos i
        WHERE i.usuario_id = :usuarioId AND i.deleted_at IS NULL
        GROUP BY mes
        ORDER BY mes DESC
    """)
    fun obtenerResumenAhorroHistorico(usuarioId: Int): Flow<List<ResumenAhorroTupla>>
}

data class ResumenAhorroTupla(
    val mes: String,
    val ingresos: Int,
    val gastos: Int,
    val ahorro: Int
)
