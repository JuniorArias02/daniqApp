package com.juniordev.daniq.core.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.juniordev.daniq.features.perfil.domain.model.UsuarioUI
import com.juniordev.daniq.core.navigation.DestinoTab
import com.juniordev.daniq.core.navigation.DestinoSidebar
import com.juniordev.daniq.core.ui.components.SidebarContent
import com.juniordev.daniq.core.ui.components.TabsNavigation
import com.juniordev.daniq.features.analitica.ui.AnaliticaPage
import com.juniordev.daniq.features.bolsillos.ui.BolsillosPage
import com.juniordev.daniq.features.inicio.ui.InicioPage
import com.juniordev.daniq.features.perfil.ui.PerfilPage
import com.juniordev.daniq.features.categorias.ui.CategoriasPage
import com.juniordev.daniq.features.movimientos.ui.MovimientosPage
import com.juniordev.daniq.features.analisis_avanzado.ui.AnalisisAvanzadoPage
import com.juniordev.daniq.features.bolsillos.ui.HistorialBolsillosPage
import androidx.lifecycle.viewmodel.compose.viewModel
import com.juniordev.daniq.features.perfil.viewmodel.PerfilViewModel
import kotlinx.coroutines.launch

import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LayoutPrincipal(
    usuarioInicial: UsuarioUI,
    perfilViewModel: PerfilViewModel = hiltViewModel()
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    
    val usuarioState by perfilViewModel.usuarioActual.collectAsState()
    val usuario = usuarioState ?: usuarioInicial
    
    val tabs = listOf(
        DestinoTab.Inicio,
        DestinoTab.Bolsillos,
        DestinoTab.Reportes,
        DestinoTab.Perfil
    )
    
    val pagerState = rememberPagerState(pageCount = { tabs.size })
    val tabSeleccionada = tabs[pagerState.currentPage]
    
    var destinoSidebarActual by remember { mutableStateOf<DestinoSidebar?>(null) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = true,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color(0xFF0D1117),
                drawerContentColor = Color.White
            ) {
                SidebarContent(
                    usuario = usuario,
                    onItemClick = { destino ->
                        scope.launch { drawerState.close() }
                        when (destino) {
                            DestinoSidebar.Inicio -> {
                                destinoSidebarActual = null
                                scope.launch { pagerState.scrollToPage(0) }
                            }
                            else -> {
                                destinoSidebarActual = destino
                            }
                        }
                    }
                )
            }
        }
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            val destino = destinoSidebarActual
            if (destino != null) {
                when (destino) {
                    is DestinoSidebar.Categoria -> {
                        CategoriasPage(
                            onOpenMenu = { scope.launch { drawerState.open() } }
                        )
                    }
                    is DestinoSidebar.Movimientos -> {
                        MovimientosPage(
                            onOpenMenu = { scope.launch { drawerState.open() } }
                        )
                    }
                    is DestinoSidebar.Analisis -> {
                        AnalisisAvanzadoPage(
                            onOpenMenu = { scope.launch { drawerState.open() } }
                        )
                    }
                    is DestinoSidebar.Configuracion -> {
                        com.juniordev.daniq.features.configuracion.ui.ConfiguracionPage(
                            onOpenMenu = { scope.launch { drawerState.open() } }
                        )
                    }
                    is DestinoSidebar.HistorialBolsillos -> {
                        HistorialBolsillosPage(
                            onBack = { destinoSidebarActual = null }
                        )
                    }
                    else -> {
                        Scaffold(
                            containerColor = Color(0xFF0D1117),
                            topBar = {
                                CenterAlignedTopAppBar(
                                    title = { Text(destino.titulo, color = Color.White) },
                                    navigationIcon = {
                                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                            Icon(Icons.Default.Menu, contentDescription = null, tint = Color.White)
                                        }
                                    },
                                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF0D1117))
                                )
                            }
                        ) { p ->
                            Box(Modifier.padding(p).fillMaxSize(), contentAlignment = Alignment.Center) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("Próximamente: ${destino.titulo}", color = Color.Gray)
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Button(
                                        onClick = { destinoSidebarActual = null },
                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF22C55E))
                                    ) {
                                        Text("Volver al Inicio", color = Color.Black)
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                Scaffold(
                    containerColor = Color(0xFF0D1117),
                    bottomBar = {
                        TabsNavigation(
                            seleccionada = tabSeleccionada,
                            onTabClick = { tab ->
                                scope.launch {
                                    pagerState.animateScrollToPage(tabs.indexOf(tab))
                                }
                            }
                        )
                    },
                    contentWindowInsets = WindowInsets.statusBars
                ) { paddingValues ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues)
                    ) {
                        HorizontalPager(
                            state = pagerState,
                            modifier = Modifier.fillMaxSize(),
                            beyondViewportPageCount = 1,
                            key = { page -> tabs[page].ruta },
                            userScrollEnabled = true
                        ) { page ->
                            val openMenu = { scope.launch { drawerState.open() } }
                            CompositionLocalProvider(LocalContentColor provides Color.White) {
                                when (tabs[page]) {
                                    DestinoTab.Inicio -> InicioPage(onOpenMenu = { openMenu() })
                                    DestinoTab.Bolsillos -> BolsillosPage(onOpenMenu = { openMenu() })
                                    DestinoTab.Reportes -> AnaliticaPage(onOpenMenu = { openMenu() })
                                    DestinoTab.Perfil -> PerfilPage(
                                        onOpenMenu = { openMenu() },
                                        viewModel = perfilViewModel
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
