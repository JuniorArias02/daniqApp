package com.juniordev.daniq.core.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notificacion_logs")
data class NotificacionLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "mensaje_id") val mensajeId: String,
    @ColumnInfo(name = "enviado_at") val enviadoAt: Long? = null
)
