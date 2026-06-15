package com.juniordev.daniq

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel
import com.juniordev.daniq.core.ui.LayoutPrincipal
import com.juniordev.daniq.features.onboarding.ui.OnboardingPage
import com.juniordev.daniq.features.onboarding.viewmodel.OnboardingViewModel
import com.juniordev.daniq.ui.theme.DaniqTheme

import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : androidx.fragment.app.FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DaniqTheme {
                val onboardingViewModel: OnboardingViewModel = hiltViewModel()
                val configuracionViewModel: com.juniordev.daniq.features.configuracion.viewmodel.ConfiguracionViewModel = hiltViewModel()
                
                val usuarioState by onboardingViewModel.usuarioActual.collectAsState()
                val estaCargando by onboardingViewModel.estaCargando.collectAsState()
                val configState by configuracionViewModel.estadoConfiguracion.collectAsState()
                
                var estaDesbloqueado by remember { mutableStateOf(false) }

                // Lógica para re-bloquear al salir/entrar (opcional, pero recomendada para "cada que salgo y entro")
                val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current
                DisposableEffect(lifecycleOwner) {
                    val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
                        if (event == androidx.lifecycle.Lifecycle.Event.ON_STOP) {
                            estaDesbloqueado = false
                        }
                    }
                    lifecycleOwner.lifecycle.addObserver(observer)
                    onDispose {
                        lifecycleOwner.lifecycle.removeObserver(observer)
                    }
                }

                if (estaCargando || configState == null) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFF0D1117)),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Color(0xFF22C55E))
                    }
                } else {
                    if (usuarioState == null) {
                        OnboardingPage(onFinalizar = { nombre ->
                            onboardingViewModel.registrarUsuario(nombre)
                        })
                    } else {
                        // Si tiene cualquier seguridad activada (Método manual O Biometría) y NO ha desbloqueado aún
                        val tieneSeguridad = configState!!.seguridadActivada || configState!!.biometriaHabilitada
                        
                        if (tieneSeguridad && !estaDesbloqueado) {
                            com.juniordev.daniq.features.configuracion.components.PantallaBloqueoReal(
                                tipoSeguridad = configState!!.tipoSeguridadActual,
                                credencialCorrecta = configState!!.credencialActual,
                                biometriaHabilitada = configState!!.biometriaHabilitada,
                                onDesbloqueado = { estaDesbloqueado = true }
                            )
                        } else {
                            // Sin seguridad o ya desbloqueado
                            LayoutPrincipal(usuarioState!!)
                        }
                    }
                }
            }
        }
    }
}
