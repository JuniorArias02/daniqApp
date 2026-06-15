package com.juniordev.daniq.features.categorias.domain.usecases

import com.juniordev.daniq.core.database.repository.CategoriaRepository
import com.juniordev.daniq.core.database.entities.CategoriaEntity
import javax.inject.Inject

class CrearCategoriaUseCase @Inject constructor(
    private val categoriaRepo: CategoriaRepository
) {
    suspend operator fun invoke(nombre: String, icono: String, color: String) {
        val nuevaCategoria = CategoriaEntity(
            nombre = nombre,
            icono = icono,
            color = color,
            createdAt = System.currentTimeMillis()
        )
        categoriaRepo.insertarCategorias(listOf(nuevaCategoria))
    }
}
