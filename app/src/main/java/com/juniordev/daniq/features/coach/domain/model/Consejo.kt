package com.juniordev.daniq.features.coach.domain.model

data class Consejo(
    val id: String,
    val titulo: String,
    val mensaje: String,
    val tipo: TipoConsejo,
    val prioridad: Int
)
