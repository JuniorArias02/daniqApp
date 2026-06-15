package com.juniordev.daniq.core.database.dao

import androidx.room.*
import com.juniordev.daniq.core.database.entities.CategoriaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoriaDao {
    @Query("SELECT * FROM categorias")
    fun obtenerTodasLasCategorias(): Flow<List<CategoriaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarCategorias(categorias: List<CategoriaEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarCategoria(categoria: CategoriaEntity)

    @Delete
    suspend fun eliminarCategoria(categoria: CategoriaEntity)

    @Query("SELECT COUNT(*) FROM categorias")
    suspend fun contarCategorias(): Int
}
