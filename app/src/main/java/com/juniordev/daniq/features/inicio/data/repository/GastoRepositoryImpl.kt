package com.juniordev.daniq.features.inicio.data.repository

import com.juniordev.daniq.core.database.dao.GastoDao
import com.juniordev.daniq.features.inicio.domain.mapper.toDomain
import com.juniordev.daniq.features.inicio.domain.mapper.toEntity
import com.juniordev.daniq.features.inicio.domain.model.GastoDomainModel
import com.juniordev.daniq.features.inicio.domain.repository.GastoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GastoRepositoryImpl @Inject constructor(
    private val gastoDao: GastoDao
) : GastoRepository {

    override suspend fun registrarGasto(gasto: GastoDomainModel) {
        gastoDao.registrarGastoConBolsillo(gasto.toEntity())
    }

    override fun obtenerTodosLosGastos(): Flow<List<GastoDomainModel>> {
        return gastoDao.obtenerTodosLosGastos().map { entities ->
            entities.map { it.toDomain() }
        }
    }
}
