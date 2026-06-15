package com.juniordev.daniq.core.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "gastos",
    foreignKeys = [
        ForeignKey(
            entity = UsuarioEntity::class,
            parentColumns = ["id"],
            childColumns = ["usuario_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = CategoriaEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoria_id"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = BolsilloEntity::class,
            parentColumns = ["id"],
            childColumns = ["bolsillo_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        androidx.room.Index(value = ["usuario_id"]),
        androidx.room.Index(value = ["categoria_id"]),
        androidx.room.Index(value = ["bolsillo_id"])
    ]
)
data class GastoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "usuario_id") val usuarioId: Int?,
    @ColumnInfo(name = "categoria_id") val categoriaId: Int,
    @ColumnInfo(name = "bolsillo_id") val bolsilloId: Int? = null,
    val monto: Int,
    val descripcion: String?,
    val fecha: Long,
    @ColumnInfo(name = "tipo_transaccion") val tipoTransaccion: String = "GASTO_REAL", // GASTO_REAL, APORTE_BOLSILLO, GASTO_BOLSILLO
    @ColumnInfo(name = "frecuencia") val frecuencia: String = "UNA_VEZ", 
    @ColumnInfo(name = "created_at") val createdAt: Long? = System.currentTimeMillis(),
    @ColumnInfo(name = "deleted_at") val deletedAt: Long? = null
)
