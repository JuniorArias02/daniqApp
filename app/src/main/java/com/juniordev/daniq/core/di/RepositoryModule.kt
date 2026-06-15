package com.juniordev.daniq.core.di

import com.juniordev.daniq.core.database.repository.*
import com.juniordev.daniq.core.database.repository.impl.*
import com.juniordev.daniq.features.configuracion.data.ConfiguracionRepositoryImpl
import com.juniordev.daniq.features.configuracion.domain.repository.ConfiguracionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindUsuarioRepository(
        usuarioRepositoryImpl: UsuarioRepositoryImpl
    ): UsuarioRepository

    @Binds
    @Singleton
    abstract fun bindBolsilloRepository(
        bolsilloRepositoryImpl: com.juniordev.daniq.features.bolsillos.data.repository.BolsilloRepositoryImpl
    ): com.juniordev.daniq.features.bolsillos.domain.repository.BolsilloRepository

    @Binds
    @Singleton
    abstract fun bindCategoriaRepository(
        categoriaRepositoryImpl: CategoriaRepositoryImpl
    ): CategoriaRepository

    @Binds
    @Singleton
    abstract fun bindMovimientoRepository(
        movimientoRepositoryImpl: MovimientoRepositoryImpl
    ): MovimientoRepository

    @Binds
    @Singleton
    abstract fun bindConfiguracionRepository(
        configuracionRepositoryImpl: ConfiguracionRepositoryImpl
    ): ConfiguracionRepository

    @Binds
    @Singleton
    abstract fun bindGastoRepository(
        gastoRepositoryImpl: com.juniordev.daniq.features.inicio.data.repository.GastoRepositoryImpl
    ): com.juniordev.daniq.features.inicio.domain.repository.GastoRepository
}
