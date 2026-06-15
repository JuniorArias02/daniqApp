package com.juniordev.daniq.core.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuario")
data class UsuarioEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val correo: String?,
    val telefono: String?,
    @ColumnInfo(name = "foto_perfil") val fotoPerfil: String?,
    @ColumnInfo(name = "created_at") val createdAt: Long? = null // Se puede manejar con Converters si se prefiere Date
)
