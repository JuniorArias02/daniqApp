package com.juniordev.daniq.core.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "bolsillos",
    foreignKeys = [
        ForeignKey(
            entity = UsuarioEntity::class,
            parentColumns = ["id"],
            childColumns = ["usuario_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [androidx.room.Index(value = ["usuario_id"])]
)
data class BolsilloEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "usuario_id") val usuarioId: Int?,
    val nombre: String,
    val imagen: String?,
    val color: String?,
    @ColumnInfo(name = "meta_monto") val metaMonto: Int? = 0,
    @ColumnInfo(name = "saldo_actual") val saldoActual: Int = 0,
    val completado: Boolean = false,
    val status: String = "ACTIVE", // ACTIVE, FINISHED, CANCELLED
    @ColumnInfo(name = "finalized_at") val finalizedAt: Long? = null,
    @ColumnInfo(name = "created_at") val createdAt: Long? = System.currentTimeMillis(),
    @ColumnInfo(name = "deleted_at") val deletedAt: Long? = null // Soft Delete
)
