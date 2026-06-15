package com.juniordev.daniq.features.coach.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.repository.CoachRepository
import com.juniordev.daniq.features.coach.domain.usecases.ObtenerConsejoCoachUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class CoachViewModel @Inject constructor(
    private val repository: CoachRepository,
    private val obtenerConsejoCoachUseCase: ObtenerConsejoCoachUseCase,
): ViewModel() {
    val consejoActual: StateFlow<Consejo?> = repository.obtenerContextoFinanciero()
        .map { contextoFinanciero ->
            obtenerConsejoCoachUseCase(contextoFinanciero)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )
}