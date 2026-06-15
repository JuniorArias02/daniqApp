package com.juniordev.daniq.features.categorias.domain.usecases

import com.juniordev.daniq.core.database.repository.CategoriaRepository
import com.juniordev.daniq.features.categorias.domain.mapper.toEntity
import com.juniordev.daniq.features.categorias.domain.model.CategoriaUI
import javax.inject.Inject

class EliminarCategoriaUseCase @Inject constructor(
    private val categoriaRepo: CategoriaRepository
) {
    suspend operator fun invoke(categoriaUI: CategoriaUI) {
        categoriaRepo.eliminarCategoria(categoriaUI.toEntity())
    }
}
