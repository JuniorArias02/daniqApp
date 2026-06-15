package com.juniordev.daniq.features.bolsillos.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juniordev.daniq.core.common.formatters.extraerMontoNumerico
import com.juniordev.daniq.core.common.formatters.formatearSinSimbolo
import com.juniordev.daniq.features.bolsillos.domain.model.BolsilloUI

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModalMovimientoBolsillo(
    bolsillo: BolsilloUI,
    esAporte: Boolean, // true = Aporte, false = Retiro
    saldoDisponible: String,
    onConfirmar: (Int) -> Unit,
    onDismiss: () -> Unit
) {
    var montoText by remember { mutableStateOf("") }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    
    val colorAccion = if (esAporte) Color(0xFF22C55E) else Color(0xFFEF4444)
    val titulo = if (esAporte) "Aportar a ${bolsillo.nombre}" else "Retirar de ${bolsillo.nombre}"
    val icono = if (esAporte) Icons.Default.ArrowUpward else Icons.Default.ArrowDownward
    
    val montoNumerico = montoText.extraerMontoNumerico().toInt()
    val esValido = montoNumerico > 0

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color(0xFF09090B),
        scrimColor = Color.Black.copy(alpha = 0.7f),
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
        dragHandle = {
            BottomSheetDefaults.DragHandle(color = Color.White.copy(alpha = 0.1f))
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 40.dp, top = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Icono Dinámico
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(colorAccion.copy(alpha = 0.1f))
                    .border(1.dp, colorAccion.copy(alpha = 0.2f), RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icono,
                    contentDescription = null,
                    tint = colorAccion,
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = titulo,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Black,
                textAlign = TextAlign.Center
            )
            
            Text(
                text = if (esAporte) "Saldo disponible: $saldoDisponible" else "Saldo en bolsillo: ${bolsillo.saldoActualStr}",
                color = Color(0xFFA1A1AA),
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 4.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Input de Monto Estilizado con Formato en Tiempo Real
            OutlinedTextField(
                value = montoText,
                onValueChange = { input ->
                    val numerico = input.extraerMontoNumerico()
                    if (numerico <= 999999999) {
                        montoText = if (numerico == 0.0) "" else numerico.toInt().formatearSinSimbolo()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { 
                    Text(
                        "0", 
                        modifier = Modifier.fillMaxWidth(), 
                        textAlign = TextAlign.Center,
                        fontSize = 42.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White.copy(alpha = 0.1f)
                    ) 
                },
                textStyle = LocalTextStyle.current.copy(
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center,
                    color = colorAccion
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    cursorColor = colorAccion
                ),
                prefix = { Text("$", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = colorAccion) }
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Botón de Acción
            Button(
                onClick = { onConfirmar(montoNumerico) },
                enabled = esValido,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorAccion,
                    contentColor = Color.Black,
                    disabledContainerColor = Color.White.copy(alpha = 0.05f),
                    disabledContentColor = Color.White.copy(alpha = 0.2f)
                )
            ) {
                Text(
                    text = if (esAporte) "CONFIRMAR APORTE" else "CONFIRMAR RETIRO",
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp
                )
            }
        }
    }
}

