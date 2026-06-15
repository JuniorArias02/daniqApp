package com.juniordev.daniq.core.database.dao

import androidx.room.*
import com.juniordev.daniq.core.database.entities.BolsilloEntity
import com.juniordev.daniq.core.database.entities.MovimientoBolsilloEntity
import kotlinx.coroutines.flow.Flow

@Dao
abstract class BolsilloDao {

    @Query("SELECT * FROM bolsillos WHERE status = 'ACTIVE' AND deleted_at IS NULL ORDER BY created_at DESC")
    abstract fun obtenerTodosLosBolsillos(): Flow<List<BolsilloEntity>>

    @Query("SELECT * FROM movimientos_bolsillo WHERE bolsillo_id = :bolsilloId ORDER BY fecha DESC")
    abstract fun obtenerMovimientoPorBolsillo(bolsilloId: Int): Flow<List<MovimientoBolsilloEntity>>

    @Query("SELECT * FROM bolsillos WHERE status IN ('FINISHED', 'CANCELLED') AND deleted_at IS NULL ORDER BY created_at DESC")
    abstract fun obtenerHistorialBolsillos(): Flow<List<BolsilloEntity>>

    @Query("SELECT * FROM bolsillos WHERE id = :id AND status = 'ACTIVE' AND deleted_at IS NULL")
    abstract fun obtenerBolsilloPorId(id: Int): Flow<BolsilloEntity?>

    @Upsert
    abstract suspend fun insertarBolsillo(bolsillo: BolsilloEntity)

    @Query("UPDATE bolsillos SET deleted_at = :fecha WHERE id = :id")
    abstract suspend fun softDeleteBolsillo(id: Int, fecha: Long = System.currentTimeMillis())

    @Query("UPDATE bolsillos SET nombre = :nombre, color = :color, imagen = :imagen, meta_monto = :metaMonto WHERE id = :id")
    abstract suspend fun actualizarBolsillo(id: Int, nombre: String, color: String, imagen: String?, metaMonto: Int)

    // --- Lógica de Movimientos (Nivel Bancario) ---

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    protected abstract suspend fun insertarMovimientoInterno(movimiento: MovimientoBolsilloEntity)

    @Query("UPDATE bolsillos SET saldo_actual = saldo_actual + :monto WHERE id = :bolsilloId")
    protected abstract suspend fun actualizarSaldo(bolsilloId: Int, monto: Int)

    @Query("UPDATE bolsillos SET completado = 1 WHERE id = :bolsilloId AND saldo_actual >= meta_monto AND meta_monto > 0")
    protected abstract suspend fun verificarMetaCumplida(bolsilloId: Int)

    @Transaction
    open suspend fun registrarMovimiento(
        bolsilloId: Int,
        monto: Int,
        descripcion: String,
        tipo: String // "APORTE" o "RETIRO"
    ) {
        val montoReal = if (tipo == "RETIRO" && monto > 0) -monto else monto

        val movimiento = MovimientoBolsilloEntity(
            bolsilloId = bolsilloId,
            monto = montoReal,
            tipo = tipo,
            descripcion = descripcion,
            fecha = System.currentTimeMillis()
        )

        insertarMovimientoInterno(movimiento)
        actualizarSaldo(bolsilloId, montoReal)
        
        if (tipo == "APORTE") {
            verificarMetaCumplida(bolsilloId)
        } else {
            // Si es un retiro, marcamos como no completado si bajó de la meta
            dbActualizarCompletado(bolsilloId, 0)
        }
    }

    @Query("UPDATE bolsillos SET completado = :estado WHERE id = :id")
    protected abstract suspend fun dbActualizarCompletado(id: Int, estado: Int)

    @Insert
    protected abstract suspend fun insertarGasto(gasto: com.juniordev.daniq.core.database.entities.GastoEntity)

    @Query("UPDATE bolsillos SET status = :status, finalized_at = :fecha WHERE id = :id")
    protected abstract suspend fun actualizarStatusBolsilloConFecha(id: Int, status: String, fecha: Long? = null)

    @Query("UPDATE bolsillos SET status = :status WHERE id = :id")
    protected abstract suspend fun actualizarStatusBolsillo(id: Int, status: String)

    @Transaction
    open suspend fun finalizarMeta(bolsilloId: Int, usuarioId: Int) {
        // 1. Obtener datos del bolsillo
        val bolsillo = obtenerBolsilloSincrono(bolsilloId) ?: return
        val fechaActual = System.currentTimeMillis()

        // 2. Cambiar estado a FINISHED y registrar fecha
        actualizarStatusBolsilloConFecha(bolsilloId, "FINISHED", fechaActual)

        // 3. Buscar una categoría válida para el gasto (evitando error FK si la 1 no existe)
        val catId = obtenerCualquierCategoriaId() ?: 99 // 99 es la de sistema por defecto

        // 4. Crear Gasto Automático
        val gasto = com.juniordev.daniq.core.database.entities.GastoEntity(
            usuarioId = bolsillo.usuarioId,
            categoriaId = catId,
            bolsilloId = bolsilloId,
            monto = bolsillo.saldoActual,
            descripcion = "Meta finalizada: ${bolsillo.nombre}",
            fecha = System.currentTimeMillis(),
            tipoTransaccion = "GASTO_REAL"
        )
        insertarGasto(gasto)
    }

    @Query("SELECT id FROM categorias LIMIT 1")
    abstract suspend fun obtenerCualquierCategoriaId(): Int?

    @Transaction
    open suspend fun romperMeta(bolsilloId: Int) {
        // 1. Cambiar estado a CANCELLED
        actualizarStatusBolsillo(bolsilloId, "CANCELLED")
        
        // Al cambiar el status a CANCELLED, el saldo_actual ya no se restará en obtenerSaldoDisponible,
        // lo que equivale a que el dinero "vuelve" al saldo general.
    }

    @Query("SELECT * FROM bolsillos WHERE id = :id")
    abstract suspend fun obtenerBolsilloSincrono(id: Int): BolsilloEntity?

    // --- Consultas de Saldo ---

    @Query("""
        SELECT 
            (SELECT IFNULL(SUM(monto), 0) FROM ingresos WHERE usuario_id = :usuarioId AND deleted_at IS NULL) - 
            (SELECT IFNULL(SUM(monto), 0) FROM gastos WHERE usuario_id = :usuarioId AND deleted_at IS NULL AND tipo_transaccion = 'GASTO_REAL') - 
            (SELECT IFNULL(SUM(saldo_actual), 0) FROM bolsillos WHERE usuario_id = :usuarioId AND status = 'ACTIVE' AND deleted_at IS NULL)
    """)
    abstract fun obtenerSaldoDisponible(usuarioId: Int): Flow<Int>

    @Query("SELECT SUM(saldo_actual) FROM bolsillos WHERE deleted_at IS NULL")
    abstract fun obtenerTotalEnBolsillos(): Flow<Int?>

    @Transaction
    @Query("""
        SELECT 
            b.*, 
            b.saldo_actual as totalCalculado,
            (SELECT SUM(g.monto) FROM gastos g WHERE g.deleted_at IS NULL AND g.bolsillo_id = b.id) as totalGastado
        FROM bolsillos b
        WHERE b.deleted_at IS NULL AND b.status = 'ACTIVE'
    """)
    abstract fun obtenerTodosLosBolsillosConTotal(): Flow<List<BolsilloResumen>>

    @Transaction
    open suspend fun eliminarBolsilloConDevolucion(id: Int) {
        // Al marcarlo como CANCELLED, el saldo_actual deja de restarse del saldo disponible general,
        // devolviendo efectivamente el dinero al saldo base.
        actualizarStatusBolsillo(id, "CANCELLED")
        eliminarBolsillo(id)
    }

    @Query("DELETE FROM bolsillos WHERE id = :id")
    abstract suspend fun eliminarBolsillo(id: Int)
}

data class BolsilloResumen(
    @Embedded val bolsillo: BolsilloEntity,
    val totalCalculado: Int?,
    val totalGastado: Int?
)
