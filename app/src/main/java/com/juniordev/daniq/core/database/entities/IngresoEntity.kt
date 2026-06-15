package com.juniordev.daniq.core.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "ingresos",
    foreignKeys = [
        ForeignKey(
            entity = UsuarioEntity::class,
            parentColumns = ["id"],
            childColumns = ["usuario_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = BolsilloEntity::class,
            parentColumns = ["id"],
            childColumns = ["bolsillo_id"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [
        androidx.room.Index(value = ["usuario_id"]),
        androidx.room.Index(value = ["bolsillo_id"])
    ]
)
data class IngresoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "usuario_id") val usuarioId: Int?,
    @ColumnInfo(name = "bolsillo_id") val bolsilloId: Int? = null,
    val monto: Int,
    val descripcion: String?,
    val fecha: Long,
    @ColumnInfo(name = "created_at") val createdAt: Long? = System.currentTimeMillis(),
    @ColumnInfo(name = "deleted_at") val deletedAt: Long? = null // Soft Delete
)
