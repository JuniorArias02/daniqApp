package com.juniordev.daniq.features.bolsillos.domain.model

data class BolsilloUI(
    val id: Int,
    val nombre: String,
    val metaMontoStr: String,
    val saldoActualStr: String,
    val progreso: Float,
    val metaCumplida: Boolean,
    val color: String?,
    val imagen: String?,
    val saldoRaw: Int, // Útil para lógica interna si se requiere
    val fechaFinalizado: String? = null
)

data class MetaBolsilloUI(
    val id: Int,
    val nombre: String,
    val monto: String
)
