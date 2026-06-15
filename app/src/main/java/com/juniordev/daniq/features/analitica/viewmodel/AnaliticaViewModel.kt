package com.juniordev.daniq.features.analitica.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juniordev.daniq.features.analitica.domain.model.AnaliticaEstado
import com.juniordev.daniq.features.analitica.domain.usecases.ObtenerAnaliticaUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class AnaliticaViewModel @Inject constructor(
    private val obtenerAnaliticaUseCase: ObtenerAnaliticaUseCase
) : ViewModel() {

    // Estado Único
    val estadoAnalitica: StateFlow<AnaliticaEstado> = obtenerAnaliticaUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = AnaliticaEstado()
        )
}
