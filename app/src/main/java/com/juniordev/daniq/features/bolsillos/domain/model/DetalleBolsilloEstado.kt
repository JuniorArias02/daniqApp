package com.juniordev.daniq.features.bolsillos.domain.model

data class DetalleBolsilloEstado(
    val bolsillo: BolsilloDomainModel? = null,
    val totalPresupuestado: Int = 0,
    val totalEjecutado: Int = 0,
    val progreso: Float = 0f,
    val movimientos: List<MovimientoBolsilloUI> = emptyList()
)
