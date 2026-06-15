package com.juniordev.daniq.features.analisis_avanzado.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Wallet
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.core.graphics.toColorInt
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juniordev.daniq.core.common.formatters.formatearAMoneda
import com.juniordev.daniq.features.analisis_avanzado.domain.model.*

@Composable
fun TarjetasPulsoFinanciero(pulso: PulsoFinancieroUI) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        PulsoCard(
            titulo = "Ingresos",
            monto = pulso.totalIngresado,
            color = Color(0xFF22C55E),
            icon = Icons.Default.ArrowUpward,
            modifier = Modifier.weight(1f)
        )
        PulsoCard(
            titulo = "Gastos",
            monto = pulso.totalGastado,
            color = Color(0xFFEF4444),
            icon = Icons.Default.ArrowDownward,
            modifier = Modifier.weight(1f)
        )
    }
    Spacer(Modifier.height(12.dp))
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.05f),
                shape = RoundedCornerShape(24.dp)
            ),
        shape = RoundedCornerShape(24.dp),
        color = Color.White.copy(alpha = 0.03f)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier.size(48.dp).clip(CircleShape).background(Color(0xFF3B82F6).copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Wallet, contentDescription = null, tint = Color(0xFF3B82F6), modifier = Modifier.size(22.dp))
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text("DISPONIBLE REAL", color = Color(0xFFA1A1AA), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                Text(pulso.disponibleReal.formatearAMoneda(), color = Color(0xFFFAFAFA), fontSize = 24.sp, fontWeight = FontWeight.Black)
            }
        }
    }
}

@Composable
private fun PulsoCard(titulo: String, monto: Int, color: Color, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier) {
    Surface(
        modifier = modifier.border(
            width = 1.dp,
            color = Color.White.copy(alpha = 0.05f),
            shape = RoundedCornerShape(24.dp)
        ),
        shape = RoundedCornerShape(24.dp),
        color = Color.White.copy(alpha = 0.03f)
    ) {
        Column(Modifier.padding(20.dp)) {
            Box(
                modifier = Modifier.size(32.dp).clip(CircleShape).background(color.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(16.dp))
            }
            Spacer(Modifier.height(16.dp))
            Text(titulo.uppercase(), color = Color(0xFFA1A1AA), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp)
            Text(monto.formatearAMoneda(), color = Color(0xFFFAFAFA), fontSize = 18.sp, fontWeight = FontWeight.Black)
        }
    }
}

@Composable
fun GraficoDonaGastos(grafico: GraficoDonaUI) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.08f), Color.White.copy(alpha = 0.02f))
                ),
                shape = RoundedCornerShape(28.dp)
            ),
        shape = RoundedCornerShape(28.dp),
        color = Color.White.copy(alpha = 0.05f)
    ) {
        Column(Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Distribución de Capital", color = Color(0xFFFAFAFA), fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(32.dp))
            
            Box(contentAlignment = Alignment.Center) {
                Canvas(modifier = Modifier.size(200.dp)) {
                    var startAngle = -90f
                    grafico.categorias.forEach { cat ->
                        val sweepAngle = cat.porcentaje * 360f
                        drawArc(
                            color = Color(cat.color.toColorInt()),
                            startAngle = startAngle,
                            sweepAngle = sweepAngle,
                            useCenter = false,
                            style = Stroke(width = 35f, cap = StrokeCap.Round),
                            size = Size(size.width, size.height)
                        )
                        startAngle += sweepAngle
                    }
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("TOTAL GASTADO", color = Color(0xFFA1A1AA), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Text(grafico.totalGastado.formatearAMoneda(), color = Color(0xFFFAFAFA), fontSize = 18.sp, fontWeight = FontWeight.Black)
                }
            }
            
            Spacer(Modifier.height(32.dp))
            
            grafico.categorias.take(4).forEach { cat ->
                Row(
                    Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.size(10.dp).background(Color(cat.color.toColorInt()), CircleShape))
                    Spacer(Modifier.width(12.dp))
                    Text(cat.nombre, color = Color(0xFFFAFAFA), fontSize = 13.sp, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                    Column(horizontalAlignment = Alignment.End) {
                        Text(cat.monto.formatearAMoneda(), color = Color(0xFFFAFAFA), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text("${(cat.porcentaje * 100).toInt()}%", color = Color(0xFF22C55E), fontSize = 11.sp, fontWeight = FontWeight.Black)
                    }
                }
            }
        }
    }
}

@Composable
fun ListaTermometroBolsillos(bolsillos: List<TermometroBolsilloUI>) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        bolsillos.forEach { bolsillo ->
            BolsilloTermometroCard(bolsillo)
        }
    }
}

@Composable
fun BolsilloTermometroCard(bolsillo: TermometroBolsilloUI) {
    var expandido by remember { mutableStateOf(false) }
    val colorBolsillo = try { Color(bolsillo.color.toColorInt()) } catch(e: Exception) { Color(0xFF22C55E) }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.05f),
                shape = RoundedCornerShape(24.dp)
            )
            .clickable { expandido = !expandido },
        shape = RoundedCornerShape(24.dp),
        color = Color.White.copy(alpha = 0.03f)
    ) {
        Column(Modifier.padding(20.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text(bolsillo.nombre, color = Color(0xFFFAFAFA), fontWeight = FontWeight.Black, fontSize = 17.sp)
                    Text("Meta: ${bolsillo.metaTotal.formatearAMoneda()}", color = Color(0xFFA1A1AA), fontSize = 12.sp, fontWeight = FontWeight.Medium)
                }
                IconButton(onClick = { expandido = !expandido }) {
                    Icon(
                        if (expandido) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = null,
                        tint = Color(0xFFA1A1AA)
                    )
                }
            }
            
            Spacer(Modifier.height(16.dp))
            
            val animatedProgress by animateFloatAsState(targetValue = bolsillo.progreso)
            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape),
                color = colorBolsillo,
                trackColor = Color.White.copy(alpha = 0.05f),
                strokeCap = StrokeCap.Round
            )
            
            Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("${(bolsillo.progreso * 100).toInt()}% COMPLETADO", color = colorBolsillo, fontSize = 11.sp, fontWeight = FontWeight.Black, letterSpacing = 0.5.sp)
                Text(bolsillo.saldoActual.formatearAMoneda(), color = Color(0xFFFAFAFA), fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
            
            AnimatedVisibility(visible = expandido) {
                Column(Modifier.padding(top = 20.dp)) {
                    HorizontalDivider(color = Color.White.copy(alpha = 0.05f))
                    Spacer(Modifier.height(16.dp))
                    bolsillo.items.forEach { item ->
                        Row(Modifier.fillMaxWidth().padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                if (item.estaCubierto) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                                contentDescription = null,
                                tint = if (item.estaCubierto) Color(0xFF22C55E) else Color(0xFFA1A1AA).copy(alpha = 0.3f),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(12.dp))
                            Text(item.nombre, color = if (item.estaCubierto) Color(0xFFFAFAFA) else Color(0xFFA1A1AA), fontSize = 14.sp, modifier = Modifier.weight(1f))
                            Text(item.precio.formatearAMoneda(), color = if (item.estaCubierto) Color(0xFFFAFAFA) else Color(0xFFA1A1AA), fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GraficoBarrasBalance(balance: List<BalanceDiaUI>) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.08f), Color.White.copy(alpha = 0.02f))
                ),
                shape = RoundedCornerShape(28.dp)
            ),
        shape = RoundedCornerShape(28.dp),
        color = Color.White.copy(alpha = 0.05f)
    ) {
        Column(Modifier.padding(24.dp)) {
            Text("Balance de Flujo Semanal", color = Color(0xFFFAFAFA), fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(32.dp))
            
            Canvas(modifier = Modifier.fillMaxWidth().height(200.dp)) {
                val maxMonto = balance.flatMap { listOf(it.ingresos, it.gastos) }.maxOrNull()?.toFloat()?.coerceAtLeast(1f) ?: 1f
                val spacing = size.width / balance.size
                val barWidth = spacing * 0.25f
                
                balance.forEachIndexed { index, data ->
                    val xBase = index * spacing + spacing / 2
                    
                    // Barra Ingresos (Verde)
                    val hIng = (data.ingresos.toFloat() / maxMonto) * size.height
                    drawRect(
                        color = Color(0xFF22C55E),
                        topLeft = Offset(xBase - barWidth - 2.dp.toPx(), size.height - hIng),
                        size = Size(barWidth, hIng)
                    )
                    
                    // Barra Gastos (Roja)
                    val hGas = (data.gastos.toFloat() / maxMonto) * size.height
                    drawRect(
                        color = Color(0xFFEF4444),
                        topLeft = Offset(xBase + 2.dp.toPx(), size.height - hGas),
                        size = Size(barWidth, hGas)
                    )
                }
            }
            
            Spacer(Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                balance.forEach { data ->
                    Text(data.etiqueta.uppercase(), color = Color(0xFFA1A1AA), fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.width(30.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                }
            }
            
            Spacer(Modifier.height(24.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                LegendItem("Ingresos", Color(0xFF22C55E))
                LegendItem("Gastos", Color(0xFFEF4444))
            }
        }
    }
}

@Composable
private fun LegendItem(label: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(8.dp).clip(CircleShape).background(color))
        Spacer(Modifier.width(6.dp))
        Text(label.uppercase(), color = Color(0xFFA1A1AA), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp)
    }
}
