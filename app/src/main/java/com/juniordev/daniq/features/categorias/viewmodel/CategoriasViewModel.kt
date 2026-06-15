package com.juniordev.daniq.features.categorias.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juniordev.daniq.features.categorias.domain.model.CategoriaUI
import com.juniordev.daniq.features.categorias.domain.model.CategoriaEstado
import com.juniordev.daniq.features.categorias.domain.usecases.CrearCategoriaUseCase
import com.juniordev.daniq.features.categorias.domain.usecases.EliminarCategoriaUseCase
import com.juniordev.daniq.features.categorias.domain.usecases.ObtenerCategoriasUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoriasViewModel @Inject constructor(
    private val obtenerCategoriasUseCase: ObtenerCategoriasUseCase,
    private val crearCategoriaUseCase: CrearCategoriaUseCase,
    private val eliminarCategoriaUseCase: EliminarCategoriaUseCase
) : ViewModel() {

    private val _estadoCategorias = MutableStateFlow(CategoriaEstado())
    val estadoCategorias: StateFlow<CategoriaEstado> = _estadoCategorias.asStateFlow()

    init {
        cargarCategorias()
    }

    private fun cargarCategorias() {
        viewModelScope.launch {
            _estadoCategorias.update { it.copy(cargando = true) }
            obtenerCategoriasUseCase().collect { lista ->
                _estadoCategorias.update { 
                    it.copy(listaCategorias = lista, cargando = false) 
                }
            }
        }
    }

    fun agregarCategoria(nombre: String, icono: String, color: String) {
        viewModelScope.launch {
            crearCategoriaUseCase(nombre, icono, color)
        }
    }

    fun eliminarCategoria(categoria: CategoriaUI) {
        viewModelScope.launch {
            eliminarCategoriaUseCase(categoria)
        }
    }
}
