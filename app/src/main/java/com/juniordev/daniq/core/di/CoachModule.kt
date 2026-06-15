package com.juniordev.daniq.core.di

import com.juniordev.daniq.features.coach.data.CoachRepositoryImpl
import com.juniordev.daniq.features.coach.domain.repository.CoachRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class CoachModule {
    @Binds
    @Singleton
    abstract fun bindCoachRepository(
        impl: CoachRepositoryImpl
    ): CoachRepository
}