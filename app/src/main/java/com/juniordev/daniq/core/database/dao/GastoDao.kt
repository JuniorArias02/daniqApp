package com.juniordev.daniq.core.database.dao

import androidx.room.*
import com.juniordev.daniq.core.database.entities.GastoEntity
import kotlinx.coroutines.flow.Flow

@Dao
abstract class GastoDao {
    @Query("SELECT * FROM gastos WHERE deleted_at IS NULL ORDER BY created_at DESC")
    abstract fun obtenerTodosLosGastos(): Flow<List<GastoEntity>>

    @Query("SELECT SUM(monto) FROM gastos WHERE deleted_at IS NULL AND tipo_transaccion = 'GASTO_REAL'")
    abstract fun obtenerTotalGastosReales(): Flow<Int?>

    @Insert
    abstract suspend fun insertarGastoInterno(gasto: GastoEntity)

    @Query("UPDATE bolsillos SET saldo_actual = saldo_actual - :monto WHERE id = :bolsilloId")
    abstract suspend fun actualizarSaldoBolsillo(bolsilloId: Int, monto: Int)

    @Transaction
    open suspend fun registrarGastoConBolsillo(gasto: GastoEntity) {
        insertarGastoInterno(gasto)
        gasto.bolsilloId?.let { id ->
            actualizarSaldoBolsillo(id, gasto.monto)
        }
    }

    @Query("UPDATE gastos SET deleted_at = :fecha WHERE id = :id")
    abstract suspend fun softDeleteGasto(id: Int, fecha: Long = System.currentTimeMillis())

    @Query("DELETE FROM gastos WHERE id = :id")
    abstract suspend fun eliminarGasto(id: Int)

    @Query("""
        SELECT c.nombre as categoriaNombre, c.color as categoriaColor, CAST(SUM(g.monto) AS INTEGER) as total 
        FROM gastos g 
        INNER JOIN categorias c ON g.categoria_id = c.id 
        WHERE g.deleted_at IS NULL AND g.tipo_transaccion = 'GASTO_REAL'
        GROUP BY c.id
    """)
    abstract fun obtenerGastosPorCategoria(): Flow<List<GastoPorCategoria>>

    @Query("""
        SELECT b.nombre as bolsilloNombre, b.color as bolsilloColor, CAST(SUM(g.monto) AS INTEGER) as total 
        FROM gastos g 
        INNER JOIN bolsillos b ON g.bolsillo_id = b.id 
        WHERE g.deleted_at IS NULL
        GROUP BY b.id
    """)
    abstract fun obtenerGastosPorBolsillo(): Flow<List<GastoPorBolsillo>>

    @Query("""
        SELECT 
            g.*, 
            c.nombre as categoriaNombre, 
            c.color as categoriaColor,
            b.nombre as bolsilloNombre,
            b.color as bolsilloColor
        FROM gastos g
        LEFT JOIN categorias c ON g.categoria_id = c.id
        LEFT JOIN bolsillos b ON g.bolsillo_id = b.id
        WHERE g.deleted_at IS NULL
        ORDER BY g.fecha DESC
    """)
    abstract fun obtenerGastosDetallados(): Flow<List<GastoDetallado>>

    @Query("""
        SELECT 
            g.*, 
            c.nombre as categoriaNombre, 
            c.color as categoriaColor,
            b.nombre as bolsilloNombre,
            b.color as bolsilloColor
        FROM gastos g
        LEFT JOIN categorias c ON g.categoria_id = c.id
        LEFT JOIN bolsillos b ON g.bolsillo_id = b.id
        WHERE g.deleted_at IS NULL AND g.bolsillo_id = :bolsilloId
        ORDER BY g.fecha DESC
    """)
    abstract fun obtenerGastosPorBolsilloId(bolsilloId: Int): Flow<List<GastoDetallado>>
}

data class GastoDetallado(
    @Embedded val gasto: GastoEntity,
    val categoriaNombre: String?,
    val categoriaColor: String?,
    val bolsilloNombre: String?,
    val bolsilloColor: String?
)

data class GastoPorCategoria(
    val categoriaNombre: String,
    val categoriaColor: String,
    val total: Int
)

data class GastoPorBolsillo(
    val bolsilloNombre: String,
    val bolsilloColor: String?,
    val total: Int
)
