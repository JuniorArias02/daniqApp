package com.juniordev.daniq.core.di

import com.juniordev.daniq.features.coach.domain.repository.CoachRepository
import com.juniordev.daniq.features.coach.domain.engine.RuleEngine
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@EntryPoint
@InstallIn(SingletonComponent::class)
interface WidgetEntryPoint {
    fun coachRepository(): CoachRepository
    fun ruleEngine(): RuleEngine
}
