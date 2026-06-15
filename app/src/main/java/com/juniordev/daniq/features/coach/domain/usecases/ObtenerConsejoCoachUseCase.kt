package com.juniordev.daniq.features.coach.domain.usecases

import com.juniordev.daniq.features.coach.domain.engine.RuleEngine
import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import javax.inject.Inject

class ObtenerConsejoCoachUseCase @Inject constructor(
    private val ruleEngine: RuleEngine
) {
    operator fun invoke(contexto: ContextoFinanciero): Consejo {
        return ruleEngine.obtenerMejorConsejo(contexto)
    }
}