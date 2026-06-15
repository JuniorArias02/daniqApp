package com.juniordev.daniq.features.configuracion.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.pow
import kotlin.math.sqrt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfigurarPatronView(
    onBack: () -> Unit,
    onConfirm: (String) -> Unit,
    isConfiguracion: Boolean = true
) {
    var puntosSeleccionados by remember { mutableStateOf<List<Int>>(emptyList()) }
    var puntosConfirmacion by remember { mutableStateOf<List<Int>>(emptyList()) }
    var esPasoConfirmacion by remember { mutableStateOf(false) }
    var toqueActual by remember { mutableStateOf<Offset?>(null) }
    var mensajeError by remember { mutableStateOf<String?>(null) }
    
    val puntosActuales = if (esPasoConfirmacion) puntosConfirmacion else puntosSeleccionados
    val esValido = puntosActuales.size >= 4

    val titulo = when {
        !isConfiguracion -> "Introduce tu Patrón"
        esPasoConfirmacion -> "Confirma tu Patrón"
        else -> "Configurar Patrón"
    }

    val subtitulo = when {
        mensajeError != null -> mensajeError!!
        !isConfiguracion -> "Dibuja el patrón de desbloqueo"
        esPasoConfirmacion -> "Repite el dibujo para confirmar"
        else -> "Une al menos 4 puntos para crear tu patrón"
    }

    Scaffold(
        containerColor = Color(0xFF0D1117),
        topBar = {
            TopAppBar(
                title = { Text(titulo, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = if (esPasoConfirmacion) { { esPasoConfirmacion = false; puntosConfirmacion = emptyList() } } else onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { 
                        if (esPasoConfirmacion) puntosConfirmacion = emptyList() else puntosSeleccionados = emptyList()
                        mensajeError = null
                    }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Reiniciar", tint = Color.Gray)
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
                if (esValido && mensajeError == null) {
                    Text(
                        text = "Patrón válido",
                        color = Color(0xFF22C55E),
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            // Área del Patrón
            Box(
                modifier = Modifier
                    .size(320.dp)
                    .pointerInput(Unit) {
                        detectDragGestures(
                            onDragStart = { offset ->
                                if (esPasoConfirmacion) puntosConfirmacion = emptyList() else puntosSeleccionados = emptyList()
                                toqueActual = offset
                                mensajeError = null
                            },
                            onDrag = { change, _ ->
                                toqueActual = change.position
                                val gridSize = size.width
                                val cellSize = gridSize / 3
                                
                                for (i in 0 until 9) {
                                    val row = i / 3
                                    val col = i % 3
                                    val centerX = col * cellSize + cellSize / 2
                                    val centerY = row * cellSize + cellSize / 2
                                    
                                    val dist = sqrt((change.position.x - centerX).pow(2) + (change.position.y - centerY).pow(2))
                                    if (dist < cellSize / 3) {
                                        if (esPasoConfirmacion) {
                                            if (i !in puntosConfirmacion) puntosConfirmacion = puntosConfirmacion + i
                                        } else {
                                            if (i !in puntosSeleccionados) puntosSeleccionados = puntosSeleccionados + i
                                        }
                                    }
                                }
                            },
                            onDragEnd = {
                                toqueActual = null
                            }
                        )
                    }
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val cellSize = size.width / 3
                    
                    // Dibujar líneas entre puntos actuales
                    if (puntosActuales.isNotEmpty()) {
                        for (i in 0 until puntosActuales.size - 1) {
                            val p1 = puntosActuales[i]
                            val p2 = puntosActuales[i+1]
                            
                            val start = Offset(
                                (p1 % 3) * cellSize + cellSize / 2,
                                (p1 / 3) * cellSize + cellSize / 2
                            )
                            val end = Offset(
                                (p2 % 3) * cellSize + cellSize / 2,
                                (p2 / 3) * cellSize + cellSize / 2
                            )
                            
                            drawLine(
                                color = if (mensajeError != null) Color(0xFFEF4444) else Color(0xFF22C55E),
                                start = start,
                                end = end,
                                strokeWidth = 8.dp.toPx()
                            )
                        }
                        
                        // Línea al toque actual
                        toqueActual?.let {
                            val lastP = puntosActuales.last()
                            val start = Offset(
                                (lastP % 3) * cellSize + cellSize / 2,
                                (lastP / 3) * cellSize + cellSize / 2
                            )
                            drawLine(
                                color = (if (mensajeError != null) Color(0xFFEF4444) else Color(0xFF22C55E)).copy(alpha = 0.5f),
                                start = start,
                                end = it,
                                strokeWidth = 4.dp.toPx()
                            )
                        }
                    }

                    // Dibujar los 9 puntos
                    for (i in 0 until 9) {
                        val row = i / 3
                        val col = i % 3
                        val center = Offset(
                            col * cellSize + cellSize / 2,
                            row * cellSize + cellSize / 2
                        )
                        
                        val estaSeleccionado = i in puntosActuales
                        
                        drawCircle(
                            color = if (estaSeleccionado) (if (mensajeError != null) Color(0xFFEF4444) else Color(0xFF22C55E)) else Color(0xFF30363D),
                            radius = if (estaSeleccionado) 12.dp.toPx() else 8.dp.toPx(),
                            center = center
                        )
                    }
                }
            }

            Button(
                onClick = {
                    if (isConfiguracion && !esPasoConfirmacion) {
                        esPasoConfirmacion = true
                    } else if (isConfiguracion && esPasoConfirmacion) {
                        if (puntosSeleccionados == puntosConfirmacion) {
                            onConfirm(puntosSeleccionados.joinToString(","))
                        } else {
                            mensajeError = "Patrón incorrecto. Inténtalo de nuevo."
                            puntosConfirmacion = emptyList()
                        }
                    } else {
                        onConfirm(puntosSeleccionados.joinToString(","))
                    }
                },
                enabled = esValido,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp)
                    .height(56.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF22C55E),
                    disabledContainerColor = Color(0xFF161B22)
                )
            ) {
                val label = when {
                    !isConfiguracion -> "Desbloquear"
                    esPasoConfirmacion -> "Verificar y Guardar"
                    else -> "Continuar"
                }
                Icon(Icons.Default.Check, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(label, fontWeight = FontWeight.Bold)
            }
        }
    }
}
