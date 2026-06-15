package com.juniordev.daniq.features.analisis_avanzado.domain.model

data class AnalisisAvanzadoUI(
    val pulsoFinanciero: PulsoFinancieroUI,
    val graficoDona: GraficoDonaUI,
    val termometroBolsillos: List<TermometroBolsilloUI>,
    val balanceBarras: List<BalanceDiaUI>
)

data class PulsoFinancieroUI(
    val totalIngresado: Int,
    val totalGastado: Int,
    val disponibleReal: Int
)

data class GraficoDonaUI(
    val totalGastado: Int,
    val categorias: List<GastoCategoriaDetalleUI>
)

data class GastoCategoriaDetalleUI(
    val nombre: String,
    val monto: Int,
    val porcentaje: Float,
    val color: String
)

data class TermometroBolsilloUI(
    val id: Int,
    val nombre: String,
    val color: String,
    val saldoActual: Int,
    val metaTotal: Int,
    val progreso: Float,
    val items: List<ItemTermometroUI> = emptyList()
)

data class ItemTermometroUI(
    val nombre: String,
    val precio: Int,
    val estaCubierto: Boolean
)

data class BalanceDiaUI(
    val etiqueta: String,
    val ingresos: Int,
    val gastos: Int
)
