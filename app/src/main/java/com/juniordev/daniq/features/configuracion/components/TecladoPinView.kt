package com.juniordev.daniq.features.configuracion.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TecladoPinView(
    onBack: () -> Unit,
    onConfirm: (String) -> Unit,
    isConfiguracion: Boolean = true
) {
    var pin by remember { mutableStateOf("") }
    var pinConfirmacion by remember { mutableStateOf("") }
    var esPasoConfirmacion by remember { mutableStateOf(false) }
    var mensajeError by remember { mutableStateOf<String?>(null) }

    val pinActual = if (esPasoConfirmacion) pinConfirmacion else pin
    val esValido = pinActual.length >= 4

    val titulo = when {
        !isConfiguracion -> "Introduce tu PIN"
        esPasoConfirmacion -> "Confirma tu PIN"
        else -> "Configurar PIN"
    }

    val subtitulo = when {
        !isConfiguracion -> "Ingresa tu clave para continuar"
        mensajeError != null -> mensajeError!!
        esPasoConfirmacion -> "Vuelve a introducir el código para verificar"
        else -> "Introduce un código de seguridad de 4-6 dígitos"
    }

    Scaffold(
        containerColor = Color(0xFF0D1117),
        topBar = {
            TopAppBar(
                title = { Text(titulo, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = if (esPasoConfirmacion) { { esPasoConfirmacion = false; pinConfirmacion = "" } } else onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF0D1117))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 40.dp)
            ) {
                Text(
                    text = subtitulo,
                    color = if (mensajeError != null) Color(0xFFEF4444) else Color.Gray,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // Indicadores de PIN
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.height(20.dp)
                ) {
                    repeat(6) { index ->
                        val activo = index < pinActual.length
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .clip(CircleShape)
                                .background(
                                    if (activo) {
                                        if (mensajeError != null) Color(0xFFEF4444) else Color(0xFF22C55E)
                                    } else Color(0xFF30363D)
                                )
                        )
                    }
                }
            }

            // Teclado Numérico
            Column(
                modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                val numbers = listOf(
                    listOf("1", "2", "3"),
                    listOf("4", "5", "6"),
                    listOf("7", "8", "9"),
                    listOf("", "0", "DEL")
                )

                numbers.forEach { row ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        row.forEach { digit ->
                            if (digit.isEmpty()) {
                                Spacer(modifier = Modifier.size(72.dp))
                            } else {
                                Box(
                                    modifier = Modifier
                                        .size(72.dp)
                                        .clip(CircleShape)
                                        .clickable {
                                            if (digit == "DEL") {
                                                if (esPasoConfirmacion) {
                                                    if (pinConfirmacion.isNotEmpty()) pinConfirmacion = pinConfirmacion.dropLast(1)
                                                } else {
                                                    if (pin.isNotEmpty()) pin = pin.dropLast(1)
                                                }
                                                mensajeError = null
                                            } else if (pinActual.length < 6) {
                                                if (esPasoConfirmacion) pinConfirmacion += digit else pin += digit
                                                mensajeError = null
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (digit == "DEL") {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.Backspace,
                                            contentDescription = null,
                                            tint = Color.White
                                        )
                                    } else {
                                        Text(digit, color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Medium)
                                    }
                                }
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Button(
                    onClick = {
                        if (isConfiguracion && !esPasoConfirmacion) {
                            esPasoConfirmacion = true
                        } else if (isConfiguracion && esPasoConfirmacion) {
                            if (pin == pinConfirmacion) {
                                onConfirm(pin)
                            } else {
                                mensajeError = "Los PIN no coinciden. Inténtalo de nuevo."
                                pinConfirmacion = ""
                            }
                        } else {
                            onConfirm(pin)
                        }
                    },
                    enabled = esValido,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF22C55E),
                        disabledContainerColor = Color(0xFF161B22)
                    )
                ) {
                    val labelBoton = when {
                        !isConfiguracion -> "Desbloquear"
                        esPasoConfirmacion -> "Verificar y Guardar"
                        else -> "Continuar"
                    }
                    if (!esPasoConfirmacion || !isConfiguracion) {
                        Icon(Icons.Default.Check, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                    Text(labelBoton, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
