package com.juniordev.daniq.features.onboarding.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juniordev.daniq.features.perfil.domain.model.UsuarioUI
import com.juniordev.daniq.features.onboarding.domain.usecases.RegistrarUsuarioUseCase
import com.juniordev.daniq.features.onboarding.domain.usecases.ObtenerUsuarioUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val obtenerUsuarioUseCase: ObtenerUsuarioUseCase,
    private val registrarUsuarioUseCase: RegistrarUsuarioUseCase
) : ViewModel() {

    private val _estaCargando = MutableStateFlow(true)
    val estaCargando: StateFlow<Boolean> = _estaCargando.asStateFlow()

    // Estado del usuario (Observado a través del UseCase)
    val usuarioActual: StateFlow<UsuarioUI?> = obtenerUsuarioUseCase()
        .onEach { _estaCargando.value = false }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun registrarUsuario(nombre: String) {
        viewModelScope.launch {
            registrarUsuarioUseCase(nombre)
        }
    }
}
