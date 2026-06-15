package com.juniordev.daniq.features.bolsillos.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.juniordev.daniq.features.bolsillos.components.*
import com.juniordev.daniq.features.bolsillos.viewmodel.DetalleBolsilloViewModel
import com.juniordev.daniq.features.inicio.components.FormularioMovimientoModal
import com.juniordev.daniq.features.inicio.domain.model.MovimientoUI
import com.juniordev.daniq.features.inicio.viewmodel.InicioViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleBolsilloPage(
        bolsilloId: Int,
        onBack: () -> Unit,
        detalleViewModel: DetalleBolsilloViewModel = viewModel(key = "bolsillo_$bolsilloId"),
        inicioViewModel: InicioViewModel = viewModel()
) {
    val estadoDetalle by detalleViewModel.estadoDetalle.collectAsState()
    val estadoInicio by inicioViewModel.estadoInicio.collectAsState()
    val error by inicioViewModel.error.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    var mostrarModalMovimiento by remember { mutableStateOf(false) }
    var movimientoParaOpciones by remember { mutableStateOf<MovimientoUI?>(null) }

    LaunchedEffect(bolsilloId) { detalleViewModel.cargarDatos(bolsilloId) }

    LaunchedEffect(error) {
        error?.let {
            snackbarHostState.showSnackbar(it)
            inicioViewModel.limpiarError()
        }
    }

    val blurAnimado by
            animateDpAsState(
                    targetValue = if (movimientoParaOpciones != null) 20.dp else 0.dp,
                    animationSpec = tween(durationMillis = 400),
                    label = "blurAnimation"
            )

    Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            containerColor = Color(0xFF09090B),
            topBar = {
                HeaderDetalleBolsillo(
                    titulo = estadoDetalle.bolsillo?.nombre ?: "Cargando...",
                    onBack = onBack,
                    modifier = Modifier.blur(blurAnimado)
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                        onClick = { mostrarModalMovimiento = true },
                        containerColor = Color(0xFF22C55E),
                        contentColor = Color(0xFF09090B),
                        shape = CircleShape,
                        modifier = Modifier.padding(bottom = 16.dp).size(64.dp)
                ) { Icon(Icons.Default.Add, contentDescription = "Añadir Gasto", modifier = Modifier.size(32.dp)) }
            }
    ) { padding ->
        LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 20.dp).blur(blurAnimado),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                contentPadding = PaddingValues(bottom = 100.dp, top = 8.dp)
        ) {
            item {
                ResumenBolsilloCard(
                        nombre = estadoDetalle.bolsillo?.nombre,
                        colorHex = estadoDetalle.bolsillo?.color,
                        imagen = estadoDetalle.bolsillo?.imagen,
                        totalEjecutado = estadoDetalle.totalEjecutado,
                        totalPresupuestado = estadoDetalle.totalPresupuestado,
                        progreso = estadoDetalle.progreso
                )
            }

            item {
                Text(
                        "Información de Reserva",
                        color = Color(0xFFFAFAFA),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 8.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                        "Esta reserva funciona como una billetera separada. Los aportes realizados aumentan el saldo de la reserva y se descuentan de tu saldo disponible general.",
                        color = Color(0xFFA1A1AA),
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                )
            }

            item {
                Text(
                    "Historial de movimientos",
                    color = Color(0xFFFAFAFA),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
            if (estadoDetalle.movimientos.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 40.dp),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        Text(
                            "No hay movimientos registrados",
                            color = Color(0xFFA1A1AA),
                            fontSize = 14.sp
                        )
                    }
                }
            } else {
                items(estadoDetalle.movimientos.size) { index ->
                    MovimientoBolsilloItem(movimiento = estadoDetalle.movimientos[index])
                }
            }
        }
    }

    AnimatedVisibility(
            visible = movimientoParaOpciones != null,
            enter = fadeIn(),
            exit = fadeOut()
    ) {
        if (movimientoParaOpciones != null) {
            BackHandler { movimientoParaOpciones = null }
            com.juniordev.daniq.features.inicio.ui.OpcionesMovimientoModal(
                    movimiento = movimientoParaOpciones!!,
                    onDismiss = { movimientoParaOpciones = null },
                    onEdit = { /* TODO */},
                    onDelete = {
                        detalleViewModel.eliminarMovimiento(movimientoParaOpciones!!.id)
                        movimientoParaOpciones = null
                    }
            )
        }
    }

    if (mostrarModalMovimiento) {
        FormularioMovimientoModal(
                esIngresoInicial = false,
                categorias = estadoInicio.categorias,
                bolsillos = estadoInicio.bolsillos,
                onDismiss = { mostrarModalMovimiento = false },
                onGuardarIngreso = { _, _ -> },
                onGuardarGasto = { monto, desc, cat, _ ->
                    inicioViewModel.agregarGastoRapido(monto, desc, cat, bolsilloId)
                    mostrarModalMovimiento = false
                }
        )
    }
}

@Composable
fun HeaderDetalleBolsillo(
    titulo: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 24.dp, start = 16.dp, end = 16.dp, bottom = 16.dp),
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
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
        Column {
            Text(
                text = titulo,
                color = Color(0xFFFAFAFA),
                fontSize = 20.sp,
                fontWeight = FontWeight.Black
            )
            Text(
                text = "DETALLE DE RESERVA",
                color = Color(0xFFA1A1AA),
                fontSize = 10.sp,
                letterSpacing = 1.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
