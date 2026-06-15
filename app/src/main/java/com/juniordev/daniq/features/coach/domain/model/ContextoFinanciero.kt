package com.juniordev.daniq.features.coach.domain.model

data class ContextoFinanciero(
    val saldoTotal: Int,
    val ingresosDelMes: Int,
    val gastosDelMes: Int,
    val porcentajeGastos: Float,
    val ultimosGastos: List<Int>,
    val diaRestanteMes: Int,
    val gastoMasAlto: Int,
    val totalMovimientosMes: Int,
    val promedioGastoDiario: Int,
    val llevaDiasSinRegistrar: Boolean,
    val esFinDeMes: Boolean,
    val esFinDeSemana: Boolean
)
