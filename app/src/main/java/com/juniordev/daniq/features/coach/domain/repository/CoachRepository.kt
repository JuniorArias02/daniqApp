package com.juniordev.daniq.features.coach.domain.repository

import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import kotlinx.coroutines.flow.Flow

interface CoachRepository {
    fun obtenerContextoFinanciero(): Flow<ContextoFinanciero>
}