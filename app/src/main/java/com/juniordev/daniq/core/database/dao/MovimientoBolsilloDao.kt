package com.juniordev.daniq.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.juniordev.daniq.core.database.entities.MovimientoBolsilloEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MovimientoBolsilloDao {
    @Insert
    suspend fun insertar(movimiento: MovimientoBolsilloEntity)

    @Query("SELECT * FROM movimientos_bolsillo WHERE bolsillo_id = :bolsilloId ORDER BY fecha DESC")
    fun obtenerPorBolsillo(bolsilloId: Int): Flow<List<MovimientoBolsilloEntity>>

    @Query("SELECT SUM(monto) FROM movimientos_bolsillo WHERE tipo = 'APORTE'")
    fun obtenerTotalAportes(): Flow<Int?>

    @Query("SELECT SUM(monto) FROM movimientos_bolsillo WHERE tipo = 'RETIRO'")
    fun obtenerTotalRetiros(): Flow<Int?>
}
