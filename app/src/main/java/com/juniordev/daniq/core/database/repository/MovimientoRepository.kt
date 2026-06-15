package com.juniordev.daniq.core.database.repository

import com.juniordev.daniq.core.database.dao.GastoPorBolsillo
import com.juniordev.daniq.core.database.dao.GastoPorCategoria
import com.juniordev.daniq.core.database.dao.ResumenAhorroTupla
import com.juniordev.daniq.core.database.entities.GastoEntity
import com.juniordev.daniq.core.database.entities.IngresoEntity
import kotlinx.coroutines.flow.Flow

interface MovimientoRepository {
    fun obtenerTodosLosIngresos(): Flow<List<IngresoEntity>>
    fun obtenerTodosLosGastos(): Flow<List<GastoEntity>>
    fun obtenerTotalIngresos(): Flow<Int?>
    fun obtenerTotalGastos(): Flow<Int?>
    suspend fun insertarIngreso(ingreso: IngresoEntity)
    suspend fun insertarGasto(gasto: GastoEntity)
    suspend fun softDeleteIngreso(id: Int)
    suspend fun softDeleteGasto(id: Int)
    suspend fun eliminarGasto(id: Int)
    suspend fun eliminarIngreso(id: Int)
    fun obtenerGastosPorCategoria(): Flow<List<GastoPorCategoria>>
    fun obtenerGastosPorBolsillo(): Flow<List<GastoPorBolsillo>>
    fun obtenerGastosPorBolsilloId(bolsilloId: Int): Flow<List<com.juniordev.daniq.core.database.dao.GastoDetallado>>
    fun obtenerResumenAhorroHistorico(usuarioId: Int): Flow<List<ResumenAhorroTupla>>
}
