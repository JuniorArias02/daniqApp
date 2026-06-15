package com.juniordev.daniq.features.inicio.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import androidx.hilt.navigation.compose.hiltViewModel
import com.juniordev.daniq.core.common.formatters.formatearFecha
import com.juniordev.daniq.core.common.formatters.formatearSinSimbolo
import com.juniordev.daniq.features.coach.ui.components.CoachWidget
import com.juniordev.daniq.features.inicio.domain.model.MovimientoUI
import com.juniordev.daniq.features.inicio.components.FormularioMovimientoModal
import com.juniordev.daniq.features.inicio.components.MovimientoItem
import com.juniordev.daniq.features.inicio.components.ResumenSaldoCard
import com.juniordev.daniq.features.inicio.viewmodel.InicioViewModel

@Composable
fun InicioPage(
    onOpenMenu: () -> Unit,
    inicioViewModel: InicioViewModel = viewModel()
) {
    val estado by inicioViewModel.estadoInicio.collectAsState()
    val error by inicioViewModel.error.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    
    val configuracionViewModel: com.juniordev.daniq.features.configuracion.viewmodel.ConfiguracionViewModel = hiltViewModel()
    val configState by configuracionViewModel.estadoConfiguracion.collectAsState()
    val context = androidx.compose.ui.platform.LocalContext.current

    // Manejo de errores (Snackbar)
    LaunchedEffect(error) {
        error?.let {
            snackbarHostState.showSnackbar(it)
            inicioViewModel.limpiarError()
        }
    }

    // Actualizar el Widget del escritorio cuando cambien los movimientos
    LaunchedEffect(estado.movimientosRecientes) {
        com.juniordev.daniq.features.coach.ui.appwidget.CoachWidgetReceiver.update(context)
    }

    var mostrarModalMovimiento by remember { mutableStateOf(false) }
    var esIngresoSeleccionado by remember { mutableStateOf(true) }
    
    // Estados para el Long Press y Edición
    var movimientoParaOpciones by remember { mutableStateOf<MovimientoUI?>(null) }
    var movimientoParaEditar by remember { mutableStateOf<MovimientoUI?>(null) }

    // Modal de Edición (Reutilizando el formulario)
    if (movimientoParaEditar != null) {
        val mov = movimientoParaEditar!!
        
        key(mov.id) {
            FormularioMovimientoModal(
                esIngresoInicial = mov.tipo == "INGRESO",
                categorias = estado.categorias,
                bolsillos = estado.bolsillos,
                movimientoExistente = mov,
                onDismiss = { movimientoParaEditar = null },
                onGuardarIngreso = { monto, descripcion ->
                    inicioViewModel.editarIngreso(mov.id, monto, descripcion, mov.fecha)
                    movimientoParaEditar = null
                },
                onGuardarGasto = { monto, descripcion, catId, bolsilloId ->
                    inicioViewModel.editarGasto(mov.id, monto, descripcion, catId, bolsilloId, mov.fecha)
                    movimientoParaEditar = null
                }
            )
        }
    }

    // Modal de Opciones con EFECTO BLUR PURO (Overlay sin oscuridad)
    AnimatedVisibility(
        visible = movimientoParaOpciones != null,
        enter = fadeIn(),
        exit = fadeOut()
    ) {
        if (movimientoParaOpciones != null) {
            BackHandler { movimientoParaOpciones = null }
            OpcionesMovimientoModal(
                movimiento = movimientoParaOpciones!!,
                onDismiss = { movimientoParaOpciones = null },
                onEdit = {
                    movimientoParaEditar = movimientoParaOpciones
                    movimientoParaOpciones = null
                },
                onDelete = {
                    val mov = movimientoParaOpciones!!
                    if (mov.tipo == "INGRESO") inicioViewModel.eliminarIngreso(mov.id)
                    else inicioViewModel.eliminarGasto(mov.id)
                    movimientoParaOpciones = null
                }
            )
        }
    }

    if (mostrarModalMovimiento) {
        FormularioMovimientoModal(
            esIngresoInicial = esIngresoSeleccionado,
            categorias = estado.categorias,
            bolsillos = estado.bolsillos,
            onDismiss = { mostrarModalMovimiento = false },
            onGuardarIngreso = { monto, descripcion ->
                inicioViewModel.agregarIngresoRapido(monto, descripcion)
                mostrarModalMovimiento = false
            },
            onGuardarGasto = { monto, descripcion, catId, bolsilloId ->
                inicioViewModel.agregarGastoRapido(monto, descripcion, catId, bolsilloId)
                mostrarModalMovimiento = false
            }
        )
    }

    val blurAnimado by animateDpAsState(
        targetValue = if (movimientoParaOpciones != null) 20.dp else 0.dp,
        animationSpec = tween(durationMillis = 400),
        label = "blurAnimation"
    )

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = Color(0xFF09090B) // Background Oficial
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 80.dp)
                    .blur(blurAnimado) // EFECTO BLUR ANIMADO
            ) {
                HeaderInicio(
                    nombreUsuario = estado.nombreUsuario,
                    fotoPerfil = estado.fotoPerfil,
                    onOpenMenu = onOpenMenu
                )
                
                ResumenSaldoCard(
                    saldoTotal = estado.saldoTotal.formatearSinSimbolo(),
                    ingresosTotales = estado.ingresosTotales.formatearSinSimbolo(),
                    gastosTotales = estado.gastosTotales.formatearSinSimbolo()
                )

                QuickActionsGrid(
                    onNuevoGasto = {
                        esIngresoSeleccionado = false
                        mostrarModalMovimiento = true
                    },
                    onNuevoIngreso = {
                        esIngresoSeleccionado = true
                        mostrarModalMovimiento = true
                    },
                    onMeta = { /* TODO */ },
                    onReporte = { /* TODO */ }
                )

                AnimatedVisibility(visible = configState?.coachHabilitado == true) {
                    CoachWidget()
                }
                
                SeccionTitulo(titulo = "Últimos Movimientos", accion = "Ver todo >")
                
                if (estado.movimientosRecientes.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No hay registros todavía. Toca el botón (+) para empezar.",
                            color = Color(0xFFA1A1AA),
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    estado.movimientosRecientes.forEach { movimiento ->
                        Box(modifier = Modifier.pointerInput(Unit) {
                            detectTapGestures(
                                onLongPress = { movimientoParaOpciones = movimiento }
                            )
                        }) {
                            MovimientoItem(
                                titulo = movimiento.descripcion,
                                fecha = com.juniordev.daniq.core.common.formatters.formatearFecha(movimiento.fecha),
                                monto = movimiento.monto.formatearSinSimbolo(),
                                categoria = movimiento.categoriaNombre,
                                esIngreso = movimiento.tipo == "INGRESO"
                            )
                        }
                    }
                }
                
                SeccionTitulo(
                    titulo = "Tus Bolsillos",
                    accion = "Ver todos",
                    onAccionClick = { /* Navegar a bolsillos */ }
                )
            }

            FloatingActionButton(
                onClick = { 
                    esIngresoSeleccionado = false
                    mostrarModalMovimiento = true 
                },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(bottom = 24.dp, end = 24.dp)
                    .size(64.dp),
                containerColor = Color(0xFF22C55E),
                contentColor = Color(0xFF09090B),
                shape = CircleShape,
                elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 8.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar", modifier = Modifier.size(32.dp))
            }
        }
    }
}

@Composable
fun QuickActionsGrid(
    onNuevoGasto: () -> Unit,
    onNuevoIngreso: () -> Unit,
    onMeta: () -> Unit,
    onReporte: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            QuickActionButton(
                titulo = "Nuevo gasto",
                icono = Icons.Default.ArrowDownward,
                color = Color(0xFFEF4444),
                onClick = onNuevoGasto,
                modifier = Modifier.weight(1f)
            )
            QuickActionButton(
                titulo = "Nuevo ingreso",
                icono = Icons.Default.ArrowUpward,
                color = Color(0xFF22C55E),
                onClick = onNuevoIngreso,
                modifier = Modifier.weight(1f)
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            QuickActionButton(
                titulo = "Meta",
                icono = Icons.Default.TrackChanges,
                color = Color(0xFF3B82F6),
                onClick = onMeta,
                modifier = Modifier.weight(1f)
            )
            QuickActionButton(
                titulo = "Reporte",
                icono = Icons.Default.BarChart,
                color = Color(0xFFF59E0B),
                onClick = onReporte,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun QuickActionButton(
    titulo: String,
    icono: ImageVector,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(80.dp),
        shape = RoundedCornerShape(20.dp),
        color = Color.White.copy(alpha = 0.03f),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = Color.White.copy(alpha = 0.05f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = titulo,
                color = Color(0xFFFAFAFA),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun OpcionesMovimientoModal(
    movimiento: MovimientoUI,
    onDismiss: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            dismissOnBackPress = true,
            dismissOnClickOutside = true
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.85f))
                .clickable { onDismiss() },
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .clickable(enabled = false) {},
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Cabecera: El item del movimiento
                MovimientoItem(
                    titulo = movimiento.descripcion,
                    fecha = com.juniordev.daniq.core.common.formatters.formatearFecha(movimiento.fecha),
                    monto = movimiento.monto.formatearSinSimbolo(),
                    categoria = movimiento.categoriaNombre,
                    esIngreso = movimiento.tipo == "INGRESO"
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Botón Editar
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .clickable { onEdit() },
                        color = Color.White.copy(alpha = 0.05f),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.1f)),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(Icons.Default.Edit, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Editar", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }

                    // Botón Eliminar
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .clickable { onDelete() },
                        color = Color(0xFFEF4444).copy(alpha = 0.15f),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEF4444).copy(alpha = 0.5f)),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(Icons.Default.Delete, contentDescription = null, tint = Color(0xFFEF4444), modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Eliminar", color = Color(0xFFEF4444), fontWeight = FontWeight.Bold)
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                TextButton(onClick = onDismiss) {
                    Text("CERRAR", color = Color(0xFFA1A1AA), fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                }
            }
        }
    }
}

@Composable
fun HeaderInicio(nombreUsuario: String, fotoPerfil: String?, onOpenMenu: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp, start = 16.dp, end = 16.dp, bottom = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.05f))
                    .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                if (!fotoPerfil.isNullOrEmpty()) {
                    AsyncImage(
                        model = fotoPerfil,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Icon(Icons.Default.Person, contentDescription = null, tint = Color(0xFFA1A1AA), modifier = Modifier.size(24.dp))
                }
            }

            Spacer(modifier = Modifier.width(16.dp))
            
            Column {
                Text(
                    text = "Hola $nombreUsuario",
                    color = Color(0xFFFAFAFA),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = "Bienvenido de vuelta",
                    color = Color(0xFFA1A1AA),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
        
        Row {
            IconButton(
                onClick = { /* Chat coach */ },
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.White.copy(alpha = 0.05f), CircleShape)
                    .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
            ) {
                Icon(
                    Icons.Outlined.ChatBubbleOutline,
                    contentDescription = "Coach Chat",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            IconButton(
                onClick = onOpenMenu,
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.White.copy(alpha = 0.05f), CircleShape)
                    .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
            ) {
                Icon(Icons.Default.Menu, contentDescription = "Menú", tint = Color.White, modifier = Modifier.size(20.dp))
            }
        }
    }
}

@Composable
fun SeccionTitulo(
    titulo: String, 
    accion: String? = null,
    onAccionClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = titulo, 
            color = Color(0xFFFAFAFA), 
            fontSize = 18.sp, 
            fontWeight = FontWeight.Bold,
            letterSpacing = (-0.5).sp
        )
        if (accion != null) {
            TextButton(onClick = onAccionClick) {
                Text(
                    text = accion, 
                    color = Color(0xFF22C55E), 
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
