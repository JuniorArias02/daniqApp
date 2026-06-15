package com.juniordev.daniq.features.categorias.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.juniordev.daniq.features.categorias.components.CategoriaCard
import com.juniordev.daniq.features.categorias.components.ModalNuevaCategoria
import com.juniordev.daniq.features.categorias.viewmodel.CategoriasViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriasPage(
    onOpenMenu: () -> Unit,
    viewModel: CategoriasViewModel = hiltViewModel()
) {
    val estado by viewModel.estadoCategorias.collectAsState()
    var mostrarModal by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = Color(0xFF09090B), // Background Oficial
        topBar = {
            HeaderCategorias(
                onOpenMenu = onOpenMenu,
                onAddClick = { mostrarModal = true }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            Text(
                text = "Personaliza cómo clasificas tus movimientos para un mejor control.",
                color = Color(0xFFA1A1AA),
                fontSize = 14.sp,
                modifier = Modifier.padding(bottom = 24.dp, top = 8.dp)
            )

            if (estado.listaCategorias.isEmpty() && !estado.cargando) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.Category, 
                            contentDescription = null, 
                            tint = Color(0xFFA1A1AA).copy(alpha = 0.3f),
                            modifier = Modifier.size(80.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("No tienes categorías aún.", color = Color(0xFFA1A1AA))
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(bottom = 32.dp)
                ) {
                    items(estado.listaCategorias) { categoria ->
                        CategoriaCard(
                            id = categoria.id,
                            nombre = categoria.nombre,
                            icono = categoria.icono ?: "Category",
                            colorHex = categoria.color ?: "#22C55E",
                            onDelete = { viewModel.eliminarCategoria(categoria) }
                        )
                    }
                }
            }
        }
    }

    if (mostrarModal) {
        ModalNuevaCategoria(
            onDismiss = { mostrarModal = false },
            onGuardar = { nombre, icono, color ->
                viewModel.agregarCategoria(nombre, icono, color)
                mostrarModal = false
            }
        )
    }
}

@Composable
fun HeaderCategorias(
    onOpenMenu: () -> Unit,
    onAddClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding() // Soluciona el problema de la barra de estado
            .padding(top = 16.dp, start = 20.dp, end = 20.dp, bottom = 16.dp),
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
            Column {
                Text(
                    text = "Categorías",
                    color = Color(0xFFFAFAFA),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = "GESTIÓN DE CLASIFICACIÓN",
                    color = Color(0xFF22C55E),
                    fontSize = 10.sp,
                    letterSpacing = 1.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        IconButton(
            onClick = onAddClick,
            modifier = Modifier
                .size(40.dp)
                .background(Color(0xFF22C55E), CircleShape)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Nueva", tint = Color(0xFF09090B), modifier = Modifier.size(24.dp))
        }
    }
}
