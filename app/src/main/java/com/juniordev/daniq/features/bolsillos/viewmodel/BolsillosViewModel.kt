package com.juniordev.daniq.features.bolsillos.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.juniordev.daniq.core.common.extensions.aMoneda
import com.juniordev.daniq.core.common.storage.guardarImagenInterna
import com.juniordev.daniq.features.bolsillos.domain.model.BolsilloUI
import com.juniordev.daniq.features.bolsillos.domain.model.BolsillosEstado
import com.juniordev.daniq.features.bolsillos.domain.usecases.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BolsillosViewModel @Inject constructor(
    application: Application,
    private val obtenerBolsillosUseCase: ObtenerBolsillosUseCase,
    private val crearBolsilloUseCase: CrearBolsilloUseCase,
    private val editarBolsilloUseCase: EditarBolsilloUseCase,
    private val eliminarBolsilloUseCase: EliminarBolsilloUseCase,
    private val realizarMovimientoBolsilloUseCase: RealizarMovimientoBolsilloUseCase,
    private val obtenerSaldosUseCase: ObtenerSaldosUseCase,
    private val finalizarMetaUseCase: FinalizarMetaUseCase,
    private val romperMetaUseCase: RomperMetaUseCase,
    private val obtenerHistorialBolsillosUseCase: ObtenerHistorialBolsillosUseCase
) : AndroidViewModel(application) {

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _celebracion = MutableStateFlow<String?>(null)
    val celebracion: StateFlow<String?> = _celebracion.asStateFlow()

    // Lista de bolsillos mapeada a UI
    val bolsillos: StateFlow<List<BolsilloUI>> = obtenerBolsillosUseCase()
        .map { it.listaBolsillos }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Saldo disponible formateado para la UI
    val saldoDisponible: StateFlow<String> = obtenerSaldosUseCase.obtenerSaldoDisponible()
        .map { it.aMoneda() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = "$ 0"
        )

    val historialBolsillos: StateFlow<List<BolsilloUI>> = obtenerHistorialBolsillosUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun onAportarABolsillo(bolsilloId: Int, monto: Int, descripcion: String = "Aporte manual") {
        viewModelScope.launch {
            val resultado = realizarMovimientoBolsilloUseCase(bolsilloId, monto, descripcion, "APORTE")
            resultado.onSuccess { res ->
                if (res.metaAlcanzada) {
                    _celebracion.value = "¡Felicidades! Meta alcanzada 🚀"
                }
            }.onFailure { e ->
                _error.value = e.message
            }
        }
    }

    fun onRetirarDeBolsillo(bolsilloId: Int, monto: Int, descripcion: String = "Retiro manual") {
        viewModelScope.launch {
            val resultado = realizarMovimientoBolsilloUseCase(bolsilloId, monto, descripcion, "RETIRO")
            resultado.onFailure { e ->
                _error.value = e.message
            }
        }
    }

    fun onFinalizarMeta(bolsilloId: Int) {
        viewModelScope.launch {
            finalizarMetaUseCase(bolsilloId).onFailure { e ->
                _error.value = e.message
            }
        }
    }

    fun onRomperMeta(bolsilloId: Int) {
        viewModelScope.launch {
            romperMetaUseCase(bolsilloId).onFailure { e ->
                _error.value = e.message
            }
        }
    }

    fun limpiarCelebracion() {
        _celebracion.value = null
    }

    fun agregarBolsillo(nombre: String, meta: Int, color: String, imagenUri: String?) {
        viewModelScope.launch {
            var rutaImagenInterna: String? = null
            
            imagenUri?.let { uriString ->
                try {
                    val uri = Uri.parse(uriString)
                    rutaImagenInterna = guardarImagenInterna(getApplication(), uri)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

            crearBolsilloUseCase(nombre, false, meta, color, rutaImagenInterna)
        }
    }

    fun editarBolsillo(id: Int, nombre: String, color: String, imagenUri: String?, metaMonto: Int) {
        viewModelScope.launch {
            var rutaImagenInterna: String? = imagenUri
            
            if (imagenUri?.startsWith("content://") == true) {
                try {
                    val uri = Uri.parse(imagenUri)
                    rutaImagenInterna = guardarImagenInterna(getApplication(), uri)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
            
            editarBolsilloUseCase(id, nombre, color, rutaImagenInterna, metaMonto)
        }
    }

    fun eliminarBolsillo(id: Int) {
        viewModelScope.launch {
            eliminarBolsilloUseCase(id)
        }
    }

    fun limpiarError() {
        _error.value = null
    }
}
