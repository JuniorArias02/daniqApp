package com.juniordev.daniq.features.bolsillos.domain.model

data class MovimientoBolsilloUI(
    val id: Int,
    val montoStr: String,
    val descripcion: String,
    val fechaStr : String,
    val tipo : String,
    val esPositivo: Boolean
)
