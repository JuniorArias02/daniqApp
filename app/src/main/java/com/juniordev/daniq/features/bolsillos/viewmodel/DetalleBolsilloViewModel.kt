package com.juniordev.daniq.features.bolsillos.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juniordev.daniq.features.bolsillos.domain.model.DetalleBolsilloEstado
import com.juniordev.daniq.features.bolsillos.domain.usecases.ObtenerDetalleBolsilloUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetalleBolsilloViewModel @Inject constructor(
    private val obtenerDetalleUseCase: ObtenerDetalleBolsilloUseCase,
    private val eliminarGastoUseCase: com.juniordev.daniq.features.inicio.domain.usecases.EliminarGastoUseCase
) : ViewModel() {

    private val _bolsilloId = MutableStateFlow<Int?>(null)

    @OptIn(ExperimentalCoroutinesApi::class)
    val estadoDetalle: StateFlow<DetalleBolsilloEstado> = _bolsilloId
        .filterNotNull()
        .flatMapLatest { id -> obtenerDetalleUseCase(id) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DetalleBolsilloEstado()
        )

    fun cargarDatos(bolsilloId: Int) {
        _bolsilloId.value = bolsilloId
    }

    fun eliminarMovimiento(id: Int) {
        viewModelScope.launch {
            eliminarGastoUseCase(id)
        }
    }
}
