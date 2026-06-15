package com.juniordev.daniq.core.di

import android.content.Context
import com.juniordev.daniq.core.database.AppDatabase
import com.juniordev.daniq.core.database.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.obtenerInstancia(context)
    }

    @Provides
    fun provideUsuarioDao(db: AppDatabase): UsuarioDao = db.usuarioDao()

    @Provides
    fun provideIngresoDao(db: AppDatabase): IngresoDao = db.ingresoDao()

    @Provides
    fun provideGastoDao(db: AppDatabase): GastoDao = db.gastoDao()

    @Provides
    fun provideCategoriaDao(db: AppDatabase): CategoriaDao = db.categoriaDao()

    @Provides
    fun provideBolsilloDao(db: AppDatabase): BolsilloDao = db.bolsilloDao()

    @Provides
    fun provideConfiguracionDao(db: AppDatabase): ConfiguracionDao = db.configuracionDao()
}
