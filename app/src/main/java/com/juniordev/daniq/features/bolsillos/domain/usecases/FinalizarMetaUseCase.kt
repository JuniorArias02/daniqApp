package com.juniordev.daniq.features.bolsillos.domain.usecases

import com.juniordev.daniq.features.bolsillos.domain.repository.BolsilloRepository
import javax.inject.Inject

class FinalizarMetaUseCase @Inject constructor(
    private val repository: BolsilloRepository
) {
    suspend operator fun invoke(bolsilloId: Int): Result<Unit> {
        return try {
            repository.finalizarMeta(bolsilloId)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
