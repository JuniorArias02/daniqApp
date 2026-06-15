package com.juniordev.daniq.features.bolsillos.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.juniordev.daniq.features.bolsillos.viewmodel.BolsillosViewModel
import com.juniordev.daniq.features.bolsillos.domain.model.BolsilloUI
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistorialBolsillosPage(
    onBack: () -> Unit,
    viewModel: BolsillosViewModel = hiltViewModel()
) {
    val historialRaw by viewModel.historialBolsillos.collectAsState()
    val historial = historialRaw.filter { it.metaCumplida }

    Scaffold(
        containerColor = Color(0xFF09090B),
        topBar = {
            HeaderHistorial(onBack = onBack)
        }
    ) { padding ->
        if (historial.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("No hay metas finalizadas aún", color = Color(0xFFA1A1AA))
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(historial) { bolsillo ->
                    HistorialBolsilloItem(bolsillo)
                }
            }
        }
    }
}

@Composable
fun HeaderHistorial(onBack: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp, start = 16.dp, end = 16.dp, bottom = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .size(40.dp)
                .background(Color.White.copy(alpha = 0.05f), CircleShape)
                .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = Color.White, modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = "Historial de Metas",
            color = Color(0xFFFAFAFA),
            fontSize = 24.sp,
            fontWeight = FontWeight.Black
        )
    }
}

@Composable
fun HistorialBolsilloItem(bolsillo: BolsilloUI) {
    val accentColor = try {
        Color(android.graphics.Color.parseColor(bolsillo.color ?: "#22C55E"))
    } catch (e: Exception) {
        Color(0xFF22C55E)
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.08f),
                        Color.White.copy(alpha = 0.02f)
                    )
                ),
                shape = RoundedCornerShape(24.dp)
            ),
        shape = RoundedCornerShape(24.dp),
        color = Color.White.copy(alpha = 0.05f)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(accentColor.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                if (bolsillo.imagen != null) {
                    AsyncImage(
                        model = File(bolsillo.imagen),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Icon(
                        imageVector = if (bolsillo.metaCumplida) Icons.Default.CheckCircle else Icons.Default.Cancel,
                        contentDescription = null,
                        tint = if (bolsillo.metaCumplida) Color(0xFFFFD700) else Color(0xFFA1A1AA),
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = bolsillo.nombre,
                    color = Color(0xFFFAFAFA),
                    fontWeight = FontWeight.Black,
                    fontSize = 17.sp
                )
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 2.dp)) {
                    Text(
                        text = if (bolsillo.metaCumplida) "COMPLETADA" else "CANCELADA",
                        color = if (bolsillo.metaCumplida) Color(0xFFFFD700) else Color(0xFFA1A1AA),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp
                    )
                }
                if (bolsillo.fechaFinalizado != null) {
                    Text(
                        text = bolsillo.fechaFinalizado,
                        color = Color(0xFFA1A1AA),
                        fontSize = 11.sp,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }
            
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = bolsillo.saldoActualStr,
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    fontSize = 16.sp
                )
                Text(
                    text = "Meta: ${bolsillo.metaMontoStr}",
                    color = Color(0xFFA1A1AA),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
