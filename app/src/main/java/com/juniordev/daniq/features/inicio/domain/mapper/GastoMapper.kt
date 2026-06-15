package com.juniordev.daniq.features.inicio.domain.mapper

import com.juniordev.daniq.core.database.entities.GastoEntity
import com.juniordev.daniq.features.inicio.domain.model.GastoDomainModel

fun GastoDomainModel.toEntity(): GastoEntity {
    return GastoEntity(
        id = this.id,
        usuarioId = this.usuarioId,
        categoriaId = this.categoriaId,
        bolsilloId = this.bolsilloId,
        monto = this.monto,
        descripcion = this.descripcion,
        fecha = this.fecha,
        tipoTransaccion = this.tipoTransaccion
    )
}

fun GastoEntity.toDomain(): GastoDomainModel {
    return GastoDomainModel(
        id = this.id,
        usuarioId = this.usuarioId,
        categoriaId = this.categoriaId,
        bolsilloId = this.bolsilloId,
        monto = this.monto,
        descripcion = this.descripcion,
        fecha = this.fecha,
        tipoTransaccion = this.tipoTransaccion
    )
}
