package com.juniordev.daniq.features.onboarding.domain.usecases

import com.juniordev.daniq.core.database.entities.CategoriaEntity
import com.juniordev.daniq.core.database.entities.UsuarioEntity
import com.juniordev.daniq.core.database.repository.CategoriaRepository
import com.juniordev.daniq.core.database.repository.UsuarioRepository
import javax.inject.Inject

class RegistrarUsuarioUseCase @Inject constructor(
    private val usuarioRepo: UsuarioRepository,
    private val categoriaRepo: CategoriaRepository
) {
    suspend operator fun invoke(nombre: String) {
        val nuevoUsuario = UsuarioEntity(
            id = 1,
            nombre = nombre,
            correo = null,
            telefono = null,
            fotoPerfil = null,
            createdAt = System.currentTimeMillis()
        )
        usuarioRepo.guardarUsuario(nuevoUsuario)
        crearCategoriasPorDefecto()
    }

    private suspend fun crearCategoriasPorDefecto() {
        if (categoriaRepo.contarCategorias() == 0) {
            val categorias = listOf(
                CategoriaEntity(id = 99, nombre = "Aporte a Bolsillo", icono = "inventory_2", color = "#2196F3"), // Categoría de sistema
                CategoriaEntity(nombre = "Comida", icono = "restaurant", color = "#FF5252"),
                CategoriaEntity(nombre = "Transporte", icono = "directions_car", color = "#448AFF"),
                CategoriaEntity(nombre = "Salud", icono = "medical_services", color = "#66BB6A"),
                CategoriaEntity(nombre = "Ocio", icono = "movie", color = "#FF4081"),
                CategoriaEntity(nombre = "Vivienda", icono = "home", color = "#FFA726"),
                CategoriaEntity(nombre = "Suscripciones", icono = "subscriptions", color = "#7E57C2")
            )
            categoriaRepo.insertarCategorias(categorias)
        }
    }
}
