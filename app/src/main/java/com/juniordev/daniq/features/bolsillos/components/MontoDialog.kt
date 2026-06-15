package com.juniordev.daniq.features.bolsillos.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.juniordev.daniq.core.common.formatters.extraerMontoNumerico
import com.juniordev.daniq.core.common.formatters.formatearSinSimbolo

@Composable
fun MontoDialog(
    titulo: String,
    saldoDisponible: String = "",
    onConfirmar: (Int) -> Unit,
    onCancelar: () -> Unit
) {
    var montoText by remember { mutableStateOf("") }

    val colorAccent = Color(0xFF22C55E)
    val esValido = montoText.isNotEmpty() && montoText.extraerMontoNumerico() > 0

    val animatedButtonColor by animateColorAsState(
        targetValue = if (esValido) colorAccent else Color.White.copy(alpha = 0.05f),
        animationSpec = tween(durationMillis = 300),
        label = "buttonColor"
    )

    val animatedTextColor by animateColorAsState(
        targetValue = if (esValido) Color.Black else Color.White.copy(alpha = 0.3f),
        animationSpec = tween(durationMillis = 300),
        label = "textColor"
    )

    Dialog(
        onDismissRequest = onCancelar,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .wrapContentHeight()
                .border(
                    width = 1.dp,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.12f),
                            Color.White.copy(alpha = 0.02f)
                        )
                    ),
                    shape = RoundedCornerShape(32.dp)
                ),
            shape = RoundedCornerShape(32.dp),
            color = Color(0xFF121214), // Un poco más claro que el fondo absoluto
            tonalElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = titulo,
                    color = Color(0xFFFAFAFA),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center,
                    letterSpacing = (-0.5).sp
                )

                if (saldoDisponible.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        color = Color.White.copy(alpha = 0.05f),
                        shape = CircleShape,
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
                    ) {
                        Text(
                            text = "Disponible: $$saldoDisponible",
                            color = Color(0xFFA1A1AA),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color.White.copy(alpha = 0.03f))
                        .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(24.dp))
                        .padding(vertical = 40.dp, horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "VALOR A INGRESAR",
                        color = Color(0xFFA1A1AA),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "$",
                            color = if (montoText.isEmpty()) Color.White.copy(alpha = 0.1f) else colorAccent,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Light,
                            modifier = Modifier.padding(end = 8.dp)
                        )

                        BasicTextField(
                            value = montoText,
                            onValueChange = { input ->
                                val numerico = input.extraerMontoNumerico()
                                montoText = if (numerico > 0) numerico.formatearSinSimbolo() else ""
                            },
                            textStyle = TextStyle(
                                color = Color.White,
                                fontSize = 48.sp,
                                fontWeight = FontWeight.Black,
                                textAlign = TextAlign.Start,
                                letterSpacing = (-2).sp
                            ),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            cursorBrush = SolidColor(colorAccent),
                            modifier = Modifier.width(IntrinsicSize.Min).widthIn(min = 40.dp),
                            decorationBox = { innerTextField ->
                                if (montoText.isEmpty()) {
                                    Text(
                                        text = "0",
                                        color = Color.White.copy(alpha = 0.05f),
                                        fontSize = 48.sp,
                                        fontWeight = FontWeight.Black,
                                        letterSpacing = (-2).sp
                                    )
                                }
                                innerTextField()
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FilledTonalButton(
                        onClick = onCancelar,
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = Color.White.copy(alpha = 0.05f),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("Cancelar", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }

                    Button(
                        onClick = {
                            val monto = montoText.extraerMontoNumerico().toInt()
                            if (monto > 0) onConfirmar(monto)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        enabled = esValido,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = animatedButtonColor,
                            contentColor = animatedTextColor,
                            disabledContainerColor = animatedButtonColor,
                            disabledContentColor = animatedTextColor
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("Confirmar", fontWeight = FontWeight.Black, fontSize = 16.sp)
                    }
                }
            }
        }
    }
}
