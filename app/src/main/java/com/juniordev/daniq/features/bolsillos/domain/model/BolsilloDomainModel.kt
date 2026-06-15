package com.juniordev.daniq.features.bolsillos.domain.model

data class BolsilloDomainModel(
    val id: Int,
    val nombre: String,
    val imagen: String?,
    val color: String?,
    val metaMonto: Int,
    val saldoActual: Int,
    val completado: Boolean,
    val finalizedAt: Long? = null,
    val createdAt: Long
)
