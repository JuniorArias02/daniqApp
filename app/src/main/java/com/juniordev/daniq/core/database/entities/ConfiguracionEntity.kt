package com.juniordev.daniq.core.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(tableName = "configuracion")
data class ConfiguracionEntity(
    @PrimaryKey val id: Int = 1,
    @ColumnInfo(name = "usuario_id") val usuarioId: Int,
    @ColumnInfo(name = "tipo_seguridad") val tipoSeguridad: String,
    @ColumnInfo(name = "credencial_seguridad") val credencialSeguridad: String?,
    @ColumnInfo(name = "usa_biometria") val usaBiometria: Int,
    @ColumnInfo(name = "usa_coach") val usaCoach: Int = 1,
    @ColumnInfo(name = "updated_at") val updatedAt: Long
)
