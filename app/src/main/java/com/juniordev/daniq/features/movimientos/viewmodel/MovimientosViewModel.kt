package com.juniordev.daniq.features.movimientos.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juniordev.daniq.features.movimientos.domain.model.MovimientosEstado
import com.juniordev.daniq.features.movimientos.domain.usecases.ObtenerMovimientosUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class MovimientosViewModel @Inject constructor(
    private val obtenerMovimientosUseCase: ObtenerMovimientosUseCase
) : ViewModel() {

    private val _estado = MutableStateFlow(MovimientosEstado(estaCargando = true))
    val estado: StateFlow<MovimientosEstado> = _estado.asStateFlow()

    init {
        obtenerMovimientos()
    }

    private fun obtenerMovimientos() {
        obtenerMovimientosUseCase()
            .onEach { movimientos ->
                _estado.update { it.copy(listaMovimientos = movimientos, estaCargando = false) }
            }
            .launchIn(viewModelScope)
    }
}
