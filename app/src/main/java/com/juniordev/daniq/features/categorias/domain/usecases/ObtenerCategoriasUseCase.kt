package com.juniordev.daniq.features.categorias.domain.usecases

import com.juniordev.daniq.core.database.repository.CategoriaRepository
import com.juniordev.daniq.features.categorias.domain.mapper.toUI
import com.juniordev.daniq.features.categorias.domain.model.CategoriaUI
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ObtenerCategoriasUseCase @Inject constructor(
    private val categoriaRepo: CategoriaRepository
) {
    operator fun invoke(): Flow<List<CategoriaUI>> = 
        categoriaRepo.obtenerTodasLasCategorias().map { lista -> 
            lista.filter { it.id != 99 } // Filtrar categoría de sistema
                 .map { it.toUI() }
        }
}
