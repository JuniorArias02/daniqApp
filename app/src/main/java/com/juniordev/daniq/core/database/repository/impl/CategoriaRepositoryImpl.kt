package com.juniordev.daniq.core.database.repository.impl

import com.juniordev.daniq.core.database.dao.CategoriaDao
import com.juniordev.daniq.core.database.entities.CategoriaEntity
import com.juniordev.daniq.core.database.repository.CategoriaRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CategoriaRepositoryImpl @Inject constructor(
    private val categoriaDao: CategoriaDao
) : CategoriaRepository {

    override fun obtenerTodasLasCategorias(): Flow<List<CategoriaEntity>> = categoriaDao.obtenerTodasLasCategorias()

    override suspend fun insertarCategorias(categorias: List<CategoriaEntity>) {
        categoriaDao.insertarCategorias(categorias)
    }

    override suspend fun contarCategorias(): Int = categoriaDao.contarCategorias()

    override suspend fun eliminarCategoria(categoria: CategoriaEntity) {
        categoriaDao.eliminarCategoria(categoria)
    }
}
