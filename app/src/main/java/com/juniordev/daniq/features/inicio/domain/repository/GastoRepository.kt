package com.juniordev.daniq.features.inicio.domain.repository

import com.juniordev.daniq.features.inicio.domain.model.GastoDomainModel
import kotlinx.coroutines.flow.Flow

interface GastoRepository {
    suspend fun registrarGasto(gasto: GastoDomainModel)
    fun obtenerTodosLosGastos(): Flow<List<GastoDomainModel>>
}
