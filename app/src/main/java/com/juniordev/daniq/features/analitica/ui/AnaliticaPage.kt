package com.juniordev.daniq.features.analitica.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.juniordev.daniq.core.common.formatters.formatearAMoneda
import com.juniordev.daniq.features.analitica.components.*
import com.juniordev.daniq.features.analitica.viewmodel.AnaliticaViewModel

@Composable
fun AnaliticaPage(
    onOpenMenu: () -> Unit = {},
    viewModel: AnaliticaViewModel = viewModel()
) {
    val estado by viewModel.estadoAnalitica.collectAsState()

    Scaffold(
        containerColor = Color(0xFF09090B)
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(28.dp),
            contentPadding = PaddingValues(top = 24.dp, bottom = 100.dp)
        ) {
            // Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onOpenMenu,
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.White.copy(alpha = 0.05f), CircleShape)
                            .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
                    ) {
                        Icon(Icons.Default.Menu, contentDescription = "Menú", tint = Color.White, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Analítica", color = Color(0xFFFAFAFA), fontSize = 24.sp, fontWeight = FontWeight.Black)
                            Spacer(modifier = Modifier.width(12.dp))
                            Surface(
                                color = Color(0xFF22C55E).copy(alpha = 0.1f),
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(0.5.dp, Color(0xFF22C55E).copy(alpha = 0.4f))
                            ) {
                                Text(
                                    "LIVE",
                                    color = Color(0xFF22C55E),
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Black,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text("INTELIGENCIA FINANCIERA", color = Color(0xFFA1A1AA), fontSize = 11.sp, letterSpacing = 1.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Card de Balance Principal (Glassmorphism)
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            brush = Brush.verticalGradient(
                                listOf(Color.White.copy(alpha = 0.08f), Color.White.copy(alpha = 0.02f))
                            ),
                            shape = RoundedCornerShape(32.dp)
                        ),
                    shape = RoundedCornerShape(32.dp),
                    color = Color.White.copy(alpha = 0.05f)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "BALANCE DISPONIBLE", 
                                color = Color(0xFFA1A1AA), 
                                fontSize = 11.sp, 
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                            Icon(Icons.Default.AutoGraph, contentDescription = null, tint = Color(0xFF22C55E), modifier = Modifier.size(20.dp))
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        
                        Text(
                            text = estado.balanceActual.formatearAMoneda(),
                            color = Color(0xFFFAFAFA),
                            fontSize = 38.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = (-1).sp
                        )

                        // Badge de Ahorro del Mes
                        Row(
                            modifier = Modifier
                                .padding(top = 8.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFF22C55E).copy(alpha = 0.1f))
                                .border(0.5.dp, Color(0xFF22C55E).copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.Savings, 
                                contentDescription = null, 
                                tint = Color(0xFF22C55E), 
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Ahorro este mes: ${estado.totalAhorradoMes.formatearAMoneda()}",
                                color = Color(0xFF22C55E),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(32.dp))
                        
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.White.copy(alpha = 0.03f), RoundedCornerShape(24.dp))
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            IndicatorVertical(
                                label = "Ingresos",
                                monto = estado.totalIngresos.formatearAMoneda(),
                                color = Color(0xFF3B82F6),
                                icon = Icons.AutoMirrored.Filled.TrendingUp,
                                modifier = Modifier.weight(1f)
                            )
                            Box(modifier = Modifier.width(1.dp).height(30.dp).align(Alignment.CenterVertically).background(Color.White.copy(alpha = 0.1f)))
                            IndicatorVertical(
                                label = "Gastos",
                                monto = estado.totalGastos.formatearAMoneda(),
                                color = Color(0xFFEF4444),
                                icon = Icons.AutoMirrored.Filled.TrendingDown,
                                modifier = Modifier.weight(1f)
                            )
                            Box(modifier = Modifier.width(1.dp).height(30.dp).align(Alignment.CenterVertically).background(Color.White.copy(alpha = 0.1f)))
                            IndicatorVertical(
                                label = "Ahorro",
                                monto = estado.totalAhorradoMes.formatearAMoneda(),
                                color = Color(0xFF22C55E),
                                icon = Icons.Default.Savings,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Sección de Categorías
            item {
                SectionHeader(title = "Distribución de Gastos", subtitle = "POR CATEGORÍA")
            }

            if (estado.gastosPorCategoria.isEmpty()) {
                item {
                    EmptyAnalyticsState(text = "No hay datos de categorías aún")
                }
            } else {
                items(estado.gastosPorCategoria) { categoria ->
                    val porcentaje = if (estado.totalGastos > 0) (categoria.total / estado.totalGastos).toFloat() else 0f
                    CategoriaAnaliticaRow(
                        nombre = categoria.nombre,
                        monto = categoria.total.formatearAMoneda(),
                        porcentaje = porcentaje,
                        color = try { Color(android.graphics.Color.parseColor(categoria.color)) } catch(e: Exception) { Color.Gray }
                    )
                }
            }

            // Sección de Bolsillos
            item {
                SectionHeader(title = "Uso de Bolsillos", subtitle = "FLUJO DE EFECTIVO")
            }

            item {
                if (estado.gastosPorBolsillo.isEmpty()) {
                    EmptyAnalyticsState(text = "No has usado bolsillos todavía")
                } else {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(estado.gastosPorBolsillo) { bolsillo ->
                            BolsilloWidget(
                                nombre = bolsillo.nombre,
                                monto = bolsillo.total.formatearAMoneda(),
                                color = Color(0xFF22C55E)
                            )
                        }
                    }
                }
            }

            // Sección de Historial de Ahorro
            item {
                SectionHeader(title = "Historial de Ahorro", subtitle = "MENSUAL")
            }

            if (estado.historialAhorro.isEmpty()) {
                item {
                    EmptyAnalyticsState(text = "No hay historial disponible")
                }
            } else {
                items(estado.historialAhorro) { ahorro ->
                    HistorialAhorroRow(ahorro = ahorro)
                }
            }
        }
    }
}
