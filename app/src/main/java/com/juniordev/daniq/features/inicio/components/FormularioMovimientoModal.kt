package com.juniordev.daniq.features.inicio.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import com.juniordev.daniq.core.common.formatters.extraerMontoNumerico
import com.juniordev.daniq.core.common.formatters.formatearSinSimbolo
import com.juniordev.daniq.features.bolsillos.domain.model.BolsilloUI
import com.juniordev.daniq.features.categorias.domain.model.CategoriaUI
import com.juniordev.daniq.features.inicio.domain.model.MovimientoUI

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioMovimientoModal(
    esIngresoInicial: Boolean = true,
    categorias: List<CategoriaUI> = emptyList(),
    bolsillos: List<BolsilloUI> = emptyList(),
    movimientoExistente: MovimientoUI? = null,
    onDismiss: () -> Unit,
    onGuardarIngreso: (monto: Double, descripcion: String) -> Unit,
    onGuardarGasto: (monto: Double, descripcion: String, categoriaId: Int, bolsilloId: Int?) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var esIngreso by remember { mutableStateOf(movimientoExistente?.tipo?.let { it == "INGRESO" } ?: esIngresoInicial) }
    
    var montoText by remember { mutableStateOf(
        movimientoExistente?.monto?.formatearSinSimbolo() ?: ""
    ) }
    var descripcionText by remember { mutableStateOf(
        movimientoExistente?.descripcion ?: ""
    ) }
    
    var categoriaSeleccionada by remember { mutableStateOf<Int?>(movimientoExistente?.categoriaId) }
    var bolsilloSeleccionadoId by remember { mutableStateOf<Int?>(movimientoExistente?.bolsilloId) }

    val colorAccent by animateColorAsState(
        targetValue = if (esIngreso) Color(0xFF22C55E) else Color(0xFFFF5252),
        animationSpec = tween(300),
        label = "colorAccent"
    )
    val colorBackground = Color(0xFF0D1117)
    val colorSurface = Color(0xFF161B22)
    val colorBorder = Color(0xFF30363D)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = colorBackground,
        dragHandle = { BottomSheetDefaults.DragHandle(color = colorBorder) },
        shape = RoundedCornerShape(topStart = 36.dp, topEnd = 36.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // TÍTULO Y SELECTOR DE TIPO
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    AnimatedContent(targetState = esIngreso, label = "titulo") { isIngreso ->
                        Text(
                            text = if (isIngreso) "Nuevo Ingreso" else "Nuevo Gasto",
                            color = Color.White,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = (-0.5).sp
                        )
                    }
                    Text(
                        text = "Registra tu actividad financiera",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // SELECTOR DE TIPO TIPO PÍLDORA
            SegmentedTypeSelector(
                esIngreso = esIngreso,
                onTypeChange = { esIngreso = it }
            )

            Spacer(modifier = Modifier.height(32.dp))

            // ÁREA DE MONTO (GRAN IMPACTO VISUAL)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(32.dp))
                    .background(colorSurface)
                    .border(1.dp, colorBorder, RoundedCornerShape(32.dp))
                    .padding(vertical = 36.dp, horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "VALOR DEL MOVIMIENTO", 
                    color = colorAccent.copy(alpha = 0.8f), 
                    fontSize = 12.sp, 
                    fontWeight = FontWeight.Black, 
                    letterSpacing = 2.sp
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "$ ", 
                        color = colorAccent, 
                        fontSize = 40.sp, 
                        fontWeight = FontWeight.Black,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    
                    BasicTextField(
                        value = montoText,
                        onValueChange = { input: String ->
                            val numerico = input.extraerMontoNumerico()
                            montoText = if (numerico > 0) numerico.formatearSinSimbolo() else ""
                        },
                        textStyle = TextStyle(
                            color = Color.White,
                            fontSize = 56.sp,
                            fontWeight = FontWeight.Black,
                            textAlign = TextAlign.Start,
                            letterSpacing = (-1).sp
                        ),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        cursorBrush = SolidColor(colorAccent),
                        modifier = Modifier.width(IntrinsicSize.Min).widthIn(min = 60.dp),
                        decorationBox = { innerTextField ->
                            if (montoText.isEmpty()) {
                                Text("0", color = colorBorder, fontSize = 56.sp, fontWeight = FontWeight.Black, letterSpacing = (-1).sp)
                            }
                            innerTextField()
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // FORMULARIO DETALLES
            Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                
                OutlinedTextField(
                    value = descripcionText,
                    onValueChange = { descripcionText = it },
                    placeholder = { Text("¿En qué gastaste? Ej: Almuerzo...", color = Color.Gray) },
                    leadingIcon = {
                        Icon(Icons.Rounded.Description, contentDescription = null, tint = colorAccent)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = colorSurface,
                        unfocusedContainerColor = colorSurface,
                        focusedBorderColor = colorAccent,
                        unfocusedBorderColor = colorBorder,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = colorAccent
                    ),
                    shape = RoundedCornerShape(20.dp),
                    singleLine = true,
                    textStyle = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Medium)
                )

                // ANIMATED VISIBILITY PARA LOS GASTOS
                androidx.compose.animation.AnimatedVisibility(
                    visible = !esIngreso,
                    enter = androidx.compose.animation.expandVertically() + androidx.compose.animation.fadeIn(),
                    exit = androidx.compose.animation.shrinkVertically() + androidx.compose.animation.fadeOut()
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp), color = colorBorder.copy(alpha = 0.5f))
                        
                        if (bolsillos.isNotEmpty()) {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text("BOLSILLO DE RESERVA", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                                LazyRow(
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    contentPadding = PaddingValues(bottom = 8.dp)
                                ) {
                                    item {
                                        BolsilloChip(
                                            nombre = "Ninguno",
                                            seleccionado = bolsilloSeleccionadoId == null,
                                            onClick = { bolsilloSeleccionadoId = null }
                                        )
                                    }
                                    items(bolsillos) { bolsillo ->
                                        BolsilloChip(
                                            nombre = bolsillo.nombre,
                                            seleccionado = bolsilloSeleccionadoId == bolsillo.id,
                                            onClick = { 
                                                bolsilloSeleccionadoId = bolsillo.id
                                                categoriaSeleccionada = null
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        androidx.compose.animation.AnimatedContent(
                            targetState = bolsilloSeleccionadoId == null,
                            label = "categorias_o_aporte"
                        ) { mostrarCategorias ->
                            if (mostrarCategorias) {
                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text("CATEGORÍA", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                                    LazyRow(
                                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                                        contentPadding = PaddingValues(bottom = 8.dp)
                                    ) {
                                        items(categorias) { categoria ->
                                            CategoriaChip(
                                                nombre = categoria.nombre,
                                                seleccionado = categoriaSeleccionada == categoria.id,
                                                color = Color(categoria.color?.toColorInt() ?: 0xFFFF5252.toInt()),
                                                onClick = { categoriaSeleccionada = categoria.id }
                                            )
                                        }
                                    }
                                }
                            } else {
                                Surface(
                                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                                    color = Color(0xFF2196F3).copy(alpha = 0.1f),
                                    shape = RoundedCornerShape(20.dp),
                                    border = BorderStroke(1.dp, Color(0xFF2196F3).copy(alpha = 0.3f))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Rounded.Savings, contentDescription = null, tint = Color(0xFF2196F3), modifier = Modifier.size(24.dp))
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Text(
                                            "Aporte automático a la reserva",
                                            color = Color.White,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            val esValido = if (esIngreso) {
                montoText.extraerMontoNumerico() > 0
            } else {
                val tieneMonto = montoText.extraerMontoNumerico() > 0
                val tieneDestino = categoriaSeleccionada != null || bolsilloSeleccionadoId != null
                tieneMonto && tieneDestino
            }

            Button(
                onClick = {
                    val monto = montoText.extraerMontoNumerico()
                    if (esValido) {
                        if (esIngreso) onGuardarIngreso(monto, descripcionText)
                        else {
                            onGuardarGasto(monto, descripcionText, categoriaSeleccionada ?: 0, bolsilloSeleccionadoId)
                        }
                    }
                },
                enabled = esValido,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorAccent,
                    contentColor = Color.Black,
                    disabledContainerColor = colorAccent.copy(alpha = 0.15f),
                    disabledContentColor = Color.White.copy(alpha = 0.3f)
                ),
                shape = RoundedCornerShape(24.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp, pressedElevation = 0.dp)
            ) {
                AnimatedContent(targetState = esIngreso, label = "btn_text") { isIngreso ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (isIngreso) Icons.Rounded.AddCircle else Icons.Rounded.CheckCircle, 
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = if (isIngreso) "Añadir Ingreso" else "Registrar Gasto",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 0.5.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SegmentedTypeSelector(esIngreso: Boolean, onTypeChange: (Boolean) -> Unit) {
    Surface(
        color = Color(0xFF161B22),
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, Color(0xFF30363D)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.weight(1f)) {
                SelectorButton(
                    text = "Ingreso",
                    icon = Icons.Rounded.ArrowUpward,
                    selected = esIngreso,
                    activeColor = Color(0xFF22C55E),
                    onClick = { onTypeChange(true) }
                )
            }
            Box(modifier = Modifier.weight(1f)) {
                SelectorButton(
                    text = "Gasto",
                    icon = Icons.Rounded.ArrowDownward,
                    selected = !esIngreso,
                    activeColor = Color(0xFFFF5252),
                    onClick = { onTypeChange(false) }
                )
            }
        }
    }
}

@Composable
fun SelectorButton(text: String, icon: ImageVector, selected: Boolean, activeColor: Color, onClick: () -> Unit) {
    val bgColor by animateColorAsState(if (selected) activeColor.copy(alpha = 0.15f) else Color.Transparent, label = "bgColor")
    val contentColor by animateColorAsState(if (selected) activeColor else Color.Gray, label = "contentColor")
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(bgColor)
            .clickable { onClick() }
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(icon, contentDescription = null, tint = contentColor, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text, color = contentColor, fontSize = 15.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun CategoriaChip(
    nombre: String,
    seleccionado: Boolean,
    color: Color,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(if (seleccionado) 1.05f else 1f, label = "scale")
    val bgColor by animateColorAsState(if (seleccionado) color.copy(alpha = 0.15f) else Color(0xFF161B22), label = "bgColor")
    val borderColor by animateColorAsState(if (seleccionado) color.copy(alpha = 0.5f) else Color(0xFF30363D), label = "borderColor")
    val textColor by animateColorAsState(if (seleccionado) Color.White else Color.Gray, label = "textColor")

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = bgColor,
        border = BorderStroke(1.dp, borderColor),
        modifier = Modifier.scale(scale)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(color)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = nombre,
                color = textColor,
                fontSize = 15.sp,
                fontWeight = if (seleccionado) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}

@Composable
fun BolsilloChip(
    nombre: String,
    seleccionado: Boolean,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(if (seleccionado) 1.05f else 1f, label = "scale")
    val bgColor by animateColorAsState(if (seleccionado) Color(0xFF2196F3).copy(alpha = 0.15f) else Color(0xFF161B22), label = "bgColor")
    val borderColor by animateColorAsState(if (seleccionado) Color(0xFF2196F3).copy(alpha = 0.5f) else Color(0xFF30363D), label = "borderColor")
    val textColor by animateColorAsState(if (seleccionado) Color.White else Color.Gray, label = "textColor")
    val iconColor by animateColorAsState(if (seleccionado) Color(0xFF2196F3) else Color.Gray, label = "iconColor")

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = bgColor,
        border = BorderStroke(1.dp, borderColor),
        modifier = Modifier.scale(scale)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Rounded.Wallet, 
                contentDescription = null, 
                tint = iconColor,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = nombre,
                color = textColor,
                fontSize = 15.sp,
                fontWeight = if (seleccionado) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}
