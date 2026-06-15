package com.juniordev.daniq.core.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

// Lógica de navegación en Español (Reglas del proyecto)
sealed class DestinoTab(val ruta: String, val titulo: String, val icono: ImageVector) {
    object Inicio : DestinoTab("inicio", "Inicio", Icons.Default.Home)
    object Bolsillos : DestinoTab("bolsillos", "Bolsillos", Icons.Default.Wallet)
    object Reportes : DestinoTab("reportes", "Reportes", Icons.Default.BarChart)
    object Perfil : DestinoTab("perfil", "Perfil", Icons.Default.Person)
}

sealed class DestinoSidebar(val ruta: String, val titulo: String, val icono: ImageVector) {
    object Inicio : DestinoSidebar("inicio_side", "Inicio", Icons.Default.Home)
    object Categoria : DestinoSidebar("categoria", "Categoría", Icons.Default.Category)
    object Movimientos : DestinoSidebar("movimientos", "Movimientos", Icons.Default.History)
    object HistorialBolsillos : DestinoSidebar("historial_bolsillos", "Historial de Metas", Icons.Default.Archive)
    object Analisis : DestinoSidebar("analisis", "Análisis Avanzados", Icons.Default.Analytics)
    object Configuracion : DestinoSidebar("configuracion", "Configuración", Icons.Default.Settings)
}
