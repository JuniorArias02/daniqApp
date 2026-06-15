package com.juniordev.daniq.core.database.repository.impl

import com.juniordev.daniq.core.database.dao.GastoDetallado
import com.juniordev.daniq.core.database.dao.GastoPorBolsillo
import com.juniordev.daniq.core.database.dao.GastoPorCategoria
import com.juniordev.daniq.core.database.dao.GastoDao
import com.juniordev.daniq.core.database.dao.IngresoDao
import com.juniordev.daniq.core.database.dao.ResumenAhorroTupla
import com.juniordev.daniq.core.database.entities.GastoEntity
import com.juniordev.daniq.core.database.entities.IngresoEntity
import com.juniordev.daniq.core.database.repository.MovimientoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MovimientoRepositoryImpl @Inject constructor(
    private val ingresoDao: IngresoDao,
    private val gastoDao: GastoDao
) : MovimientoRepository {

    override fun obtenerTodosLosIngresos(): Flow<List<IngresoEntity>> = ingresoDao.obtenerTodosLosIngresos()

    override fun obtenerTodosLosGastos(): Flow<List<GastoEntity>> = gastoDao.obtenerTodosLosGastos()

    override fun obtenerTotalIngresos(): Flow<Int?> = ingresoDao.obtenerTotalIngresos()

    override fun obtenerTotalGastos(): Flow<Int?> = gastoDao.obtenerTotalGastosReales()

    override suspend fun insertarIngreso(ingreso: IngresoEntity) {
        ingresoDao.insertarIngreso(ingreso)
    }

    override suspend fun insertarGasto(gasto: GastoEntity) {
        gastoDao.registrarGastoConBolsillo(gasto)
    }

    override suspend fun softDeleteIngreso(id: Int) {
        ingresoDao.softDeleteIngreso(id)
    }

    override suspend fun softDeleteGasto(id: Int) {
        gastoDao.softDeleteGasto(id)
    }

    override suspend fun eliminarGasto(id: Int) {
        gastoDao.eliminarGasto(id)
    }

    override suspend fun eliminarIngreso(id: Int) {
        ingresoDao.eliminarIngreso(id)
    }

    override fun obtenerGastosPorCategoria(): Flow<List<GastoPorCategoria>> = gastoDao.obtenerGastosPorCategoria()

    override fun obtenerGastosPorBolsillo(): Flow<List<GastoPorBolsillo>> = gastoDao.obtenerGastosPorBolsillo()

    override fun obtenerGastosPorBolsilloId(bolsilloId: Int): Flow<List<GastoDetallado>> = 
        gastoDao.obtenerGastosPorBolsilloId(bolsilloId)

    override fun obtenerResumenAhorroHistorico(usuarioId: Int): Flow<List<ResumenAhorroTupla>> = 
        ingresoDao.obtenerResumenAhorroHistorico(usuarioId)
}
