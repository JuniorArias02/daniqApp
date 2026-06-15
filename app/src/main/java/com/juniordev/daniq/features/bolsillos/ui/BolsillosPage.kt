package com.juniordev.daniq.features.bolsillos.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.juniordev.daniq.features.bolsillos.components.BolsilloCard
import com.juniordev.daniq.features.bolsillos.components.ModalNuevoBolsillo
import com.juniordev.daniq.features.bolsillos.components.ModalMovimientoBolsillo
import com.juniordev.daniq.features.bolsillos.components.OpcionesBolsilloModal
import com.juniordev.daniq.features.bolsillos.domain.model.BolsilloUI
import com.juniordev.daniq.features.bolsillos.viewmodel.BolsillosViewModel
import com.airbnb.lottie.compose.*
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BolsillosPage(
    onOpenMenu: () -> Unit,
    onNavigateToHistorial: () -> Unit = {},
    bolsillosViewModel: BolsillosViewModel = viewModel()
) {
    val listaBolsillos by bolsillosViewModel.bolsillos.collectAsState()
    val saldoDisponible by bolsillosViewModel.saldoDisponible.collectAsState()
    val errorState by bolsillosViewModel.error.collectAsState()
    val celebracionState by bolsillosViewModel.celebracion.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    var mostrarModalNuevo by remember { mutableStateOf(false) }
    var bolsilloIdSeleccionado by remember { mutableStateOf<Int?>(null) }
    
    var bolsilloParaOpciones by remember { mutableStateOf<BolsilloUI?>(null) }
    var bolsilloParaEditar by remember { mutableStateOf<BolsilloUI?>(null) }

    // Estados para Aportar/Retirar
    var idBolsilloAccion by remember { mutableStateOf<Int?>(null) }
    var tipoAccion by remember { mutableStateOf<String?>(null) } // "APORTE" o "RETIRO"

    LaunchedEffect(errorState) {
        errorState?.let {
            snackbarHostState.showSnackbar(it)
            bolsillosViewModel.limpiarError()
        }
    }

    val blurAnimado by animateDpAsState(
        targetValue = if (bolsilloParaOpciones != null || idBolsilloAccion != null || celebracionState != null) 20.dp else 0.dp,
        animationSpec = tween(durationMillis = 400),
        label = "blurAnimation"
    )

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = Color(0xFF09090B),
        topBar = {
            HeaderBolsillos(
                onOpenMenu = onOpenMenu,
                onHistorialClick = onNavigateToHistorial,
                onNuevoClick = { mostrarModalNuevo = true },
                modifier = Modifier.blur(blurAnimado)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            if (bolsilloIdSeleccionado != null) {
                DetalleBolsilloPage(
                    bolsilloId = bolsilloIdSeleccionado!!,
                    onBack = { bolsilloIdSeleccionado = null }
                )
            } else {
                if (listaBolsillos.isEmpty()) {
                    EmptyBolsillosState(onCrearClick = { mostrarModalNuevo = true })
                } else {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(1),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxSize().blur(blurAnimado)
                    ) {
                        item {
                            Text(
                                text = "Organiza tus metas y ahorros de forma inteligente.",
                                color = Color(0xFFA1A1AA),
                                fontSize = 14.sp,
                                modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
                            )
                        }
                        items(listaBolsillos) { bolsillo ->
                            BolsilloCard(
                                bolsillo = bolsillo,
                                onAportarClick = { id -> 
                                    idBolsilloAccion = id
                                    tipoAccion = "APORTE"
                                },
                                onRetirarClick = { id -> 
                                    idBolsilloAccion = id
                                    tipoAccion = "RETIRO"
                                },
                                onFinalizarClick = { id -> bolsillosViewModel.onFinalizarMeta(id) },
                                onRomperClick = { id -> bolsillosViewModel.onRomperMeta(id) },
                                onLongClick = { bolsilloParaOpciones = bolsillo },
                                onClick = { bolsilloIdSeleccionado = bolsillo.id }
                            )
                        }
                    }
                }
            }

            // --- CAPA DE CELEBRACIÓN (Lottie) ---
            if (celebracionState != null) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.8f))
                        .clickable { bolsillosViewModel.limpiarCelebracion() },
                    contentAlignment = Alignment.Center
                ) {
                    val composition by rememberLottieComposition(LottieCompositionSpec.Url("https://assets9.lottiefiles.com/packages/lf20_u4yrau.json"))
                    val progress by animateLottieCompositionAsState(
                        composition = composition,
                        iterations = LottieConstants.IterateForever
                    )
                    
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(24.dp)
                    ) {
                        LottieAnimation(
                            composition = composition,
                            progress = { progress },
                            modifier = Modifier.size(350.dp)
                        )
                        Text(
                            text = celebracionState!!,
                            color = Color.White,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black,
                            textAlign = TextAlign.Center,
                            lineHeight = 34.sp
                        )
                        Spacer(modifier = Modifier.height(32.dp))
                        Button(
                            onClick = { bolsillosViewModel.limpiarCelebracion() },
                            modifier = Modifier.height(56.dp).fillMaxWidth(0.7f),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF22C55E))
                        ) {
                            Text("¡VAMOS POR MÁS!", color = Color.Black, fontWeight = FontWeight.Black)
                        }
                    }
                }
            }

            // Modales de Acción (Aportar/Retirar)
            if (idBolsilloAccion != null && tipoAccion != null) {
                val bolsilloSeleccionado = listaBolsillos.find { it.id == idBolsilloAccion }
                if (bolsilloSeleccionado != null) {
                    ModalMovimientoBolsillo(
                        bolsillo = bolsilloSeleccionado,
                        esAporte = tipoAccion == "APORTE",
                        saldoDisponible = saldoDisponible,
                        onConfirmar = { monto ->
                            if (tipoAccion == "APORTE") {
                                bolsillosViewModel.onAportarABolsillo(idBolsilloAccion!!, monto)
                            } else {
                                bolsillosViewModel.onRetirarDeBolsillo(idBolsilloAccion!!, monto)
                            }
                            idBolsilloAccion = null
                            tipoAccion = null
                        },
                        onDismiss = {
                            idBolsilloAccion = null
                            tipoAccion = null
                        }
                    )
                }
            }

            if (mostrarModalNuevo) {
                ModalNuevoBolsillo(
                    onDismiss = { mostrarModalNuevo = false },
                    onGuardar = { nombre, color, imagen, metaMonto ->
                        bolsillosViewModel.agregarBolsillo(nombre, metaMonto.toInt(), color, imagen)
                        mostrarModalNuevo = false
                    }
                )
            }

            if (bolsilloParaEditar != null) {
                ModalNuevoBolsillo(
                    bolsilloId = bolsilloParaEditar!!.id,
                    nombreInicial = bolsilloParaEditar!!.nombre,
                    colorInicial = bolsilloParaEditar!!.color ?: "#22C55E",
                    imagenInicial = bolsilloParaEditar!!.imagen,
                    metaMontoInicial = bolsilloParaEditar!!.saldoRaw.toDouble(),
                    onDismiss = { bolsilloParaEditar = null },
                    onGuardar = { nombre, color, imagen, metaMonto ->
                        bolsillosViewModel.editarBolsillo(
                            id = bolsilloParaEditar!!.id,
                            nombre = nombre,
                            color = color,
                            imagenUri = imagen,
                            metaMonto = metaMonto.toInt()
                        )
                        bolsilloParaEditar = null
                    }
                )
            }

            AnimatedVisibility(
                visible = bolsilloParaOpciones != null,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                if (bolsilloParaOpciones != null) {
                    BackHandler { bolsilloParaOpciones = null }
                    OpcionesBolsilloModal(
                        bolsillo = bolsilloParaOpciones!!,
                        onDismiss = { bolsilloParaOpciones = null },
                        onEdit = {
                            bolsilloParaEditar = bolsilloParaOpciones
                            bolsilloParaOpciones = null
                        },
                        onDelete = {
                            bolsillosViewModel.eliminarBolsillo(bolsilloParaOpciones!!.id)
                            bolsilloParaOpciones = null
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun HeaderBolsillos(
    onOpenMenu: () -> Unit,
    onHistorialClick: () -> Unit,
    onNuevoClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 24.dp, start = 16.dp, end = 16.dp, bottom = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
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
            Text(
                text = "Mis Bolsillos",
                color = Color(0xFFFAFAFA),
                fontSize = 24.sp,
                fontWeight = FontWeight.Black
            )
        }
        
        Row {
            IconButton(
                onClick = onHistorialClick,
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.White.copy(alpha = 0.05f), CircleShape)
                    .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
            ) {
                Icon(Icons.Default.History, contentDescription = "Historial", tint = Color.White, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(8.dp))
            IconButton(
                onClick = onNuevoClick,
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFF22C55E), CircleShape)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Nuevo", tint = Color(0xFF09090B), modifier = Modifier.size(24.dp))
            }
        }
    }
}

@Composable
fun EmptyBolsillosState(onCrearClick: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(32.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .background(Color.White.copy(alpha = 0.03f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    modifier = Modifier.size(60.dp),
                    tint = Color.Gray.copy(alpha = 0.3f)
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Aún no tienes bolsillos",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Crea una reserva para organizar tus ahorros o gastos futuros de manera inteligente.",
                color = Color(0xFFA1A1AA),
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                lineHeight = 20.sp
            )
            Button(
                onClick = onCrearClick,
                modifier = Modifier.padding(top = 32.dp).height(56.dp).fillMaxWidth(0.8f),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF22C55E)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("CREAR MI PRIMERA RESERVA", color = Color.Black, fontWeight = FontWeight.Black)
            }
        }
    }
}
