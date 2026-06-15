package com.juniordev.daniq.features.bolsillos.domain.repository

import com.juniordev.daniq.core.database.dao.GastoDetallado
import com.juniordev.daniq.core.database.entities.MovimientoBolsilloEntity
import com.juniordev.daniq.features.bolsillos.domain.model.BolsilloDomainModel
import kotlinx.coroutines.flow.Flow

interface BolsilloRepository {
    fun obtenerBolsillosActivos(): Flow<List<BolsilloDomainModel>>
    fun obtenerHistorialBolsillos(): Flow<List<BolsilloDomainModel>>
    fun obtenerSaldoDisponible(): Flow<Int>
    suspend fun registrarMovimiento(bolsilloId: Int, monto: Int, descripcion: String, tipo: String)
    
    suspend fun guardarBolsillo(nombre: String, color: String, imagen: String?, metaMonto: Int)
    
    // Mantengo estos para compatibilidad por ahora si es necesario, pero usando tipos Int
    fun obtenerBolsilloPorId(id: Int): Flow<BolsilloDomainModel?>
    suspend fun editarBolsillo(id: Int, nombre: String, color: String, imagen: String?, metaMonto: Int)
    suspend fun eliminarBolsillo(id: Int)

    suspend fun finalizarMeta(bolsilloId: Int)
    suspend fun romperMeta(bolsilloId: Int)

    fun obtenerMovimientoBolsillo(bolsilloId: Int):
            Flow<List<MovimientoBolsilloEntity>>

    fun obtenerGastoAsociadoABolsillo(bolsilloId: Int): Flow<List<GastoDetallado>>


}
