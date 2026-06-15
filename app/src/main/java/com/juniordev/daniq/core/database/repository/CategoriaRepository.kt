package com.juniordev.daniq.core.database.repository

import com.juniordev.daniq.core.database.entities.CategoriaEntity
import kotlinx.coroutines.flow.Flow

interface CategoriaRepository {
    fun obtenerTodasLasCategorias(): Flow<List<CategoriaEntity>>
    suspend fun insertarCategorias(categorias: List<CategoriaEntity>)
    suspend fun contarCategorias(): Int
    suspend fun eliminarCategoria(categoria: CategoriaEntity)
}
