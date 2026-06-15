package com.juniordev.daniq.features.analitica.domain.model

data class AnaliticaEstado(
    val totalIngresos: Int = 0,
    val totalGastos: Int = 0,
    val balanceActual: Int = 0,
    val totalAhorradoMes: Int = 0,
    val porcentajeAhorrado: Double = 0.0,
    val historialAhorro: List<ResumenAhorroHistorico> = emptyList(),
    val gastosPorCategoria: List<GastoPorCategoriaUI> = emptyList(),
    val gastosPorBolsillo: List<GastoPorBolsilloUI> = emptyList()
)
