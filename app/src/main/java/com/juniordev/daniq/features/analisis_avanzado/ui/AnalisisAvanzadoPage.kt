package com.juniordev.daniq.features.analisis_avanzado.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.juniordev.daniq.features.analisis_avanzado.components.*
import com.juniordev.daniq.features.analisis_avanzado.domain.model.AnalisisAvanzadoUI
import com.juniordev.daniq.features.analisis_avanzado.viewmodel.AnalisisAvanzadoEstado
import com.juniordev.daniq.features.analisis_avanzado.viewmodel.AnalisisAvanzadoViewModel

@Composable
fun AnalisisAvanzadoPage(
    onOpenMenu: () -> Unit,
    viewModel: AnalisisAvanzadoViewModel = hiltViewModel()
) {
    val estado by viewModel.estado.collectAsState()

    Scaffold(
        containerColor = Color(0xFF09090B)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onOpenMenu,
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White.copy(alpha = 0.05f), CircleShape)
                        .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
                ) {
                    Icon(Icons.Default.Menu, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Análisis Avanzado", color = Color(0xFFFAFAFA), fontSize = 24.sp, fontWeight = FontWeight.Black)
                    Text("ESTRATEGIA FINANCIERA", color = Color(0xFF22C55E), fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                }
            }

            when (val st = estado) {
                is AnalisisAvanzadoEstado.Cargando -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color(0xFF22C55E))
                    }
                }
                is AnalisisAvanzadoEstado.Error -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(st.mensaje, color = Color(0xFFEF4444), modifier = Modifier.padding(16.dp), fontWeight = FontWeight.Bold)
                    }
                }
                is AnalisisAvanzadoEstado.Exito -> {
                    AnalisisContent(st.datos)
                }
            }
        }
    }
}

@Composable
fun AnalisisContent(datos: AnalisisAvanzadoUI) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        // 1. Tarjetas de Pulso Financiero (KPIs)
        item {
            SeccionTitulo("Pulso Financiero", "ESTADO ACTUAL")
            Spacer(Modifier.height(16.dp))
            TarjetasPulsoFinanciero(datos.pulsoFinanciero)
        }

        // 2. Gráfico de Dona "A dónde va mi dinero"
        item {
            SeccionTitulo("Distribución de Gastos", "DÓNDE ESTÁ TU DINERO")
            Spacer(Modifier.height(16.dp))
            GraficoDonaGastos(datos.graficoDona)
        }

        // 3. Termómetro de Bolsillos (Progreso de Metas)
        item {
            SeccionTitulo("Termómetro de Bolsillos", "PROGRESO DE METAS")
            Spacer(Modifier.height(16.dp))
            ListaTermometroBolsillos(datos.termometroBolsillos)
        }

        // 4. Gráfico de Barras "Balance de Entradas y Salidas"
        item {
            SeccionTitulo("Balance Semanal", "ENTRADAS VS SALIDAS")
            Spacer(Modifier.height(16.dp))
            GraficoBarrasBalance(datos.balanceBarras)
        }
    }
}

@Composable
private fun SeccionTitulo(titulo: String, subtitulo: String) {
    Column(Modifier.fillMaxWidth()) {
        Text(subtitulo, color = Color(0xFF22C55E), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        Text(titulo, color = Color(0xFFFAFAFA), fontSize = 22.sp, fontWeight = FontWeight.Black)
    }
}
