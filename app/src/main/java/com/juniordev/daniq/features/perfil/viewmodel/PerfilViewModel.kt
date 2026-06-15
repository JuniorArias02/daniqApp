package com.juniordev.daniq.features.perfil.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juniordev.daniq.features.perfil.domain.model.UsuarioUI
import com.juniordev.daniq.features.perfil.domain.usecases.ActualizarPerfilUseCase
import com.juniordev.daniq.features.perfil.domain.usecases.ObtenerUsuarioPerfilUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PerfilViewModel @Inject constructor(
    private val obtenerUsuarioUseCase: ObtenerUsuarioPerfilUseCase,
    private val actualizarPerfilUseCase: ActualizarPerfilUseCase
) : ViewModel() {

    // Estado del Usuario (Fuente de Verdad desde UseCase)
    val usuarioActual: StateFlow<UsuarioUI?> = obtenerUsuarioUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // Estado para Alertas/Notificaciones
    private val _mensajeExito = MutableSharedFlow<String>()
    val mensajeExito = _mensajeExito.asSharedFlow()

    fun actualizarPerfil(nombre: String, correo: String, telefono: String, fotoUri: String?) {
        viewModelScope.launch {
            val actual = usuarioActual.value
            val usuarioNuevo = if (actual != null) {
                actual.copy(
                    nombre = nombre,
                    correo = correo,
                    telefono = telefono,
                    fotoPerfil = fotoUri ?: actual.fotoPerfil
                )
            } else {
                UsuarioUI(
                    id = 0,
                    nombre = nombre,
                    correo = correo,
                    telefono = telefono,
                    fotoPerfil = fotoUri
                )
            }
            actualizarPerfilUseCase(usuarioNuevo)
            _mensajeExito.emit("¡Perfil actualizado con éxito!")
        }
    }

    fun cambiarFoto(uri: String) {
        viewModelScope.launch {
            val usuario = usuarioActual.value ?: return@launch
            actualizarPerfilUseCase(usuario.copy(fotoPerfil = uri))
            _mensajeExito.emit("¡Foto de perfil actualizada!")
        }
    }
}
