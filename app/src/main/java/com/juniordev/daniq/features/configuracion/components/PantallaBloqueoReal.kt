package com.juniordev.daniq.features.configuracion.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juniordev.daniq.features.configuracion.domain.model.TipoSeguridad

@Composable
fun PantallaBloqueoReal(
    tipoSeguridad: TipoSeguridad,
    credencialCorrecta: String?,
    biometriaHabilitada: Boolean,
    onDesbloqueado: () -> Unit
) {
    var errorIntentos by remember { mutableStateOf(false) }
    val context = androidx.compose.ui.platform.LocalContext.current

    // Helper para encontrar la FragmentActivity real (evita problemas de ContextWrapper)
    val activity = remember(context) {
        var c = context
        while (c is android.content.ContextWrapper) {
            if (c is androidx.fragment.app.FragmentActivity) break
            c = c.baseContext
        }
        c as? androidx.fragment.app.FragmentActivity
    }

    // Disparar biometría automáticamente si está activa
    LaunchedEffect(biometriaHabilitada, activity) {
        if (biometriaHabilitada && activity != null) {
            com.juniordev.daniq.core.common.utils.BiometricHelper.showBiometricPrompt(
                activity = activity,
                onSuccess = { onDesbloqueado() },
                onError = { /* No hacemos nada o mostramos error */ }
            )
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D1117))
    ) {
        when (tipoSeguridad) {
            TipoSeguridad.PIN -> {
                TecladoPinView(
                    isConfiguracion = false,
                    onBack = { /* No se puede volver atrás en bloqueo */ },
                    onConfirm = { pinIngresado ->
                        if (pinIngresado == credencialCorrecta) {
                            onDesbloqueado()
                        } else {
                            errorIntentos = true
                        }
                    }
                )
            }
            TipoSeguridad.CONTRASENA -> {
                ConfigurarPasswordView(
                    isConfiguracion = false,
                    onBack = { /* No se puede volver */ },
                    onConfirm = { passIngresado ->
                        if (passIngresado == credencialCorrecta) {
                            onDesbloqueado()
                        } else {
                            errorIntentos = true
                        }
                    }
                )
            }
            TipoSeguridad.PATRON -> {
                ConfigurarPatronView(
                    isConfiguracion = false,
                    onBack = { /* No se puede volver */ },
                    onConfirm = { patronIngresado ->
                        if (patronIngresado == credencialCorrecta) {
                            onDesbloqueado()
                        } else {
                            errorIntentos = true
                        }
                    }
                )
            }
            else -> {
                // Si el método manual es "Ninguna", solo auto-desbloqueamos si la biometría TAMBIÉN está apagada
                if (!biometriaHabilitada) {
                    LaunchedEffect(Unit) { onDesbloqueado() }
                } else {
                    // Si la biometría está activa, nos quedamos en esta pantalla mostrando un icono de candado
                    // mientras el usuario usa la huella
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Text("Usa tu huella para entrar", color = Color.Gray)
                        
                        // Botón de re-intentar biometría por si se cerró el diálogo
                        TextButton(
                            onClick = {
                                val act = activity
                                if (act != null) {
                                    com.juniordev.daniq.core.common.utils.BiometricHelper.showBiometricPrompt(
                                        activity = act,
                                        onSuccess = { onDesbloqueado() },
                                        onError = { }
                                    )
                                }
                            },
                            modifier = Modifier.padding(top = 16.dp)
                        ) {
                            Text("Tocar para usar huella", color = Color(0xFF22C55E))
                        }
                    }
                }
            }
        }

        if (errorIntentos) {
            Text(
                text = "Credencial incorrecta. Inténtalo de nuevo.",
                color = Color.Red,
                fontSize = 12.sp,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 120.dp)
            )
            
            LaunchedEffect(errorIntentos) {
                kotlinx.coroutines.delay(2000)
                errorIntentos = false
            }
        }
    }
}
