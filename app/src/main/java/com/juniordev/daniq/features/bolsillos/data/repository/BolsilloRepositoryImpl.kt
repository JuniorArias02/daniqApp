package com.juniordev.daniq.features.bolsillos.data.repository

import com.juniordev.daniq.core.database.dao.BolsilloDao
import com.juniordev.daniq.core.database.dao.GastoDao
import com.juniordev.daniq.core.database.dao.GastoDetallado
import com.juniordev.daniq.core.database.entities.MovimientoBolsilloEntity
import com.juniordev.daniq.features.bolsillos.domain.mapper.toDomain
import com.juniordev.daniq.features.bolsillos.domain.model.BolsilloDomainModel
import com.juniordev.daniq.features.bolsillos.domain.repository.BolsilloRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class BolsilloRepositoryImpl @Inject constructor(
    private val bolsilloDao: BolsilloDao,
    private val gastoDao: GastoDao
) : BolsilloRepository {

    override fun obtenerBolsillosActivos(): Flow<List<BolsilloDomainModel>> {
        return bolsilloDao.obtenerTodosLosBolsillos().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun obtenerHistorialBolsillos(): Flow<List<BolsilloDomainModel>> {
        return bolsilloDao.obtenerHistorialBolsillos().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun obtenerSaldoDisponible(): Flow<Int> {
        // Asumiendo usuarioId = 1 por ahora o manejándolo desde un UseCase de sesión
        return bolsilloDao.obtenerSaldoDisponible(usuarioId = 1)
    }

    override suspend fun registrarMovimiento(
        bolsilloId: Int,
        monto: Int,
        descripcion: String,
        tipo: String
    ) {
        bolsilloDao.registrarMovimiento(bolsilloId, monto, descripcion, tipo)
    }

    override suspend fun guardarBolsillo(
        nombre: String,
        color: String,
        imagen: String?,
        metaMonto: Int
    ) {
        val nuevoBolsillo = com.juniordev.daniq.core.database.entities.BolsilloEntity(
            usuarioId = 1, // Por simplicidad ahora, idealmente obtener de UsuarioRepository
            nombre = nombre,
            color = color,
            imagen = imagen,
            metaMonto = metaMonto,
            createdAt = System.currentTimeMillis()
        )
        bolsilloDao.insertarBolsillo(nuevoBolsillo)
    }

    override suspend fun editarBolsillo(
        id: Int,
        nombre: String,
        color: String,
        imagen: String?,
        metaMonto: Int
    ) {
        bolsilloDao.actualizarBolsillo(id, nombre, color, imagen, metaMonto)
    }

    override fun obtenerBolsilloPorId(id: Int): Flow<BolsilloDomainModel?> {
        return bolsilloDao.obtenerBolsilloPorId(id).map { it?.toDomain() }
    }

    override suspend fun eliminarBolsillo(id: Int) {
        bolsilloDao.eliminarBolsilloConDevolucion(id)
    }

    override suspend fun finalizarMeta(bolsilloId: Int) {
        bolsilloDao.finalizarMeta(bolsilloId, usuarioId = 1)
    }

    override suspend fun romperMeta(bolsilloId: Int) {
        bolsilloDao.romperMeta(bolsilloId)
    }

    override fun obtenerMovimientoBolsillo(bolsilloId: Int): Flow<List<MovimientoBolsilloEntity>> {
       return bolsilloDao.obtenerMovimientoPorBolsillo(bolsilloId)
    }

    override fun obtenerGastoAsociadoABolsillo(bolsilloId: Int): Flow<List<GastoDetallado>> {
        return gastoDao.obtenerGastosPorBolsilloId(bolsilloId)
    }


}
