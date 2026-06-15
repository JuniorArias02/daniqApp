package com.juniordev.daniq.features.bolsillos.domain.mapper

import com.juniordev.daniq.core.common.extensions.aMoneda
import com.juniordev.daniq.core.common.formatters.formatearFecha
import com.juniordev.daniq.core.database.entities.BolsilloEntity
import com.juniordev.daniq.features.bolsillos.domain.model.BolsilloDomainModel
import com.juniordev.daniq.features.bolsillos.domain.model.BolsilloUI

fun BolsilloEntity.toDomain(): BolsilloDomainModel {
    return BolsilloDomainModel(
        id = this.id,
        nombre = this.nombre,
        imagen = this.imagen,
        color = this.color,
        metaMonto = this.metaMonto ?: 0,
        saldoActual = this.saldoActual,
        completado = this.completado,
        finalizedAt = this.finalizedAt,
        createdAt = this.createdAt ?: System.currentTimeMillis()
    )
}

fun BolsilloDomainModel.toUI(): BolsilloUI {
    val calculadoProgreso = if (metaMonto > 0) {
        (saldoActual.toFloat() / metaMonto.toFloat()).coerceIn(0f, 1f)
    } else 0f

    return BolsilloUI(
        id = this.id,
        nombre = this.nombre,
        metaMontoStr = this.metaMonto.aMoneda(),
        saldoActualStr = this.saldoActual.aMoneda(),
        progreso = calculadoProgreso,
        metaCumplida = this.completado,
        color = this.color,
        imagen = this.imagen,
        saldoRaw = this.saldoActual,
        fechaFinalizado = this.finalizedAt?.let { formatearFecha(it) }
    )
}

fun List<BolsilloDomainModel>.toUIList(): List<BolsilloUI> = this.map { it.toUI() }
