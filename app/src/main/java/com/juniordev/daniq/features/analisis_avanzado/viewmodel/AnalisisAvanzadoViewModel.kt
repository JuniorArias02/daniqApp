package com.juniordev.daniq.features.analisis_avanzado.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juniordev.daniq.features.analisis_avanzado.domain.model.AnalisisAvanzadoUI
import com.juniordev.daniq.features.analisis_avanzado.domain.usecases.ObtenerAnalisisAvanzadoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class AnalisisAvanzadoViewModel @Inject constructor(
    private val obtenerAnalisisAvanzadoUseCase: ObtenerAnalisisAvanzadoUseCase
) : ViewModel() {

    private val _estado = MutableStateFlow<AnalisisAvanzadoEstado>(AnalisisAvanzadoEstado.Cargando)
    val estado: StateFlow<AnalisisAvanzadoEstado> = _estado.asStateFlow()

    init {
        obtenerAnalisisAvanzadoUseCase()
            .onEach { analisis ->
                _estado.value = AnalisisAvanzadoEstado.Exito(analisis)
            }
            .catch { e ->
                _estado.value = AnalisisAvanzadoEstado.Error(e.message ?: "Error desconocido")
            }
            .launchIn(viewModelScope)
    }
}

sealed class AnalisisAvanzadoEstado {
    object Cargando : AnalisisAvanzadoEstado()
    data class Exito(val datos: AnalisisAvanzadoUI) : AnalisisAvanzadoEstado()
    data class Error(val mensaje: String) : AnalisisAvanzadoEstado()
}
