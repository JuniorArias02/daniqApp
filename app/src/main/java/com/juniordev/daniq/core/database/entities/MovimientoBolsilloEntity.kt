package com.juniordev.daniq.core.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "movimientos_bolsillo",
    foreignKeys = [
        ForeignKey(
            entity = BolsilloEntity::class,
            parentColumns = ["id"],
            childColumns = ["bolsillo_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [androidx.room.Index(value = ["bolsillo_id"])]
)
data class MovimientoBolsilloEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "bolsillo_id") val bolsilloId: Int,
    val monto: Int, // Positivo para APORTE, Negativo para RETIRO
    val tipo: String, // "APORTE" o "RETIRO"
    val descripcion: String,
    val fecha: Long = System.currentTimeMillis()
)
