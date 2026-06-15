package com.juniordev.daniq.features.inicio.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juniordev.daniq.features.inicio.domain.model.GastoDomainModel
import com.juniordev.daniq.features.inicio.domain.model.InicioEstado
import com.juniordev.daniq.features.inicio.domain.usecases.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InicioViewModel @Inject constructor(
    private val obtenerEstadoUseCase: ObtenerEstadoInicioUseCase,
    private val registrarIngresoUseCase: RegistrarIngresoUseCase,
    private val registrarGastoUseCase: RegistrarGastoUseCase,
    private val eliminarIngresoUseCase: EliminarIngresoUseCase,
    private val eliminarGastoUseCase: EliminarGastoUseCase
) : ViewModel() {

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    val estadoInicio: StateFlow<InicioEstado> = obtenerEstadoUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = InicioEstado()
        )

    fun agregarIngresoRapido(monto: Double, descripcion: String) {
        viewModelScope.launch {
            registrarIngresoUseCase(monto.toInt(), descripcion)
        }
    }

    fun agregarGastoRapido(monto: Double, descripcion: String, categoriaId: Int, bolsilloId: Int?) {
        viewModelScope.launch {
            val finalCategoriaId = if (bolsilloId != null) 99 else categoriaId
            val gasto = GastoDomainModel(
                usuarioId = 1, // Idealmente obtener de UsuarioRepository
                categoriaId = finalCategoriaId,
                bolsilloId = bolsilloId,
                monto = monto.toInt(),
                descripcion = descripcion,
                fecha = System.currentTimeMillis()
            )
            
            val resultado = registrarGastoUseCase(gasto)
            resultado.onFailure { e ->
                _error.value = e.message
            }
        }
    }

    fun editarIngreso(id: Int, monto: Double, descripcion: String, fecha: Long) {
        viewModelScope.launch {
            registrarIngresoUseCase(monto.toInt(), descripcion, id, fecha)
        }
    }

    fun editarGasto(id: Int, monto: Double, descripcion: String, categoriaId: Int, bolsilloId: Int?, fecha: Long) {
        viewModelScope.launch {
            val finalCategoriaId = if (bolsilloId != null) 99 else categoriaId
            val gasto = GastoDomainModel(
                id = id,
                usuarioId = 1,
                categoriaId = finalCategoriaId,
                bolsilloId = bolsilloId,
                monto = monto.toInt(),
                descripcion = descripcion,
                fecha = fecha
            )
            
            val resultado = registrarGastoUseCase(gasto)
            resultado.onFailure { e ->
                _error.value = e.message
            }
        }
    }

    fun eliminarIngreso(id: Int) {
        viewModelScope.launch {
            eliminarIngresoUseCase(id)
        }
    }

    fun eliminarGasto(id: Int) {
        viewModelScope.launch {
            eliminarGastoUseCase(id)
        }
    }
    
    fun limpiarError() {
        _error.value = null
    }
}
