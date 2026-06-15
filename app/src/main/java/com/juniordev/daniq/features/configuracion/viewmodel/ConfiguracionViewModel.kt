package com.juniordev.daniq.features.configuracion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juniordev.daniq.features.configuracion.domain.model.ConfiguracionUI
import com.juniordev.daniq.features.configuracion.domain.model.TipoSeguridad
import com.juniordev.daniq.features.configuracion.domain.usecases.ActualizarTipoSeguridadUseCase
import com.juniordev.daniq.features.configuracion.domain.usecases.EliminarTodoUseCase
import com.juniordev.daniq.features.configuracion.domain.usecases.ObtenerConfiguracionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ConfiguracionViewModel @Inject constructor(
    private val obtenerConfiguracionUseCase: ObtenerConfiguracionUseCase,
    private val actualizarTipoSeguridadUseCase: ActualizarTipoSeguridadUseCase,
    private val actualizarBiometriaUseCase: com.juniordev.daniq.features.configuracion.domain.usecases.ActualizarBiometriaUseCase,
    private val actualizarCoachUseCase: com.juniordev.daniq.features.configuracion.domain.usecases.ActualizarCoachUseCase,
    private val eliminarTodoUseCase: EliminarTodoUseCase,
) : ViewModel() {

    val estadoConfiguracion: StateFlow<ConfiguracionUI?> = obtenerConfiguracionUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    fun cambiarTipoSeguridad(tipo: TipoSeguridad, credencial: String?) {
        viewModelScope.launch {
            actualizarTipoSeguridadUseCase(tipo, credencial)
        }
    }

    fun cambiarBiometria(habilitada: Boolean) {
        viewModelScope.launch {
            actualizarBiometriaUseCase(habilitada)
        }
    }

    fun cambiarEstadoCoach(habilitado: Boolean) {
        viewModelScope.launch {
            actualizarCoachUseCase(habilitado)
        }
    }

    fun borrarTodo() {
        viewModelScope.launch {
            eliminarTodoUseCase()
        }
    }
}
