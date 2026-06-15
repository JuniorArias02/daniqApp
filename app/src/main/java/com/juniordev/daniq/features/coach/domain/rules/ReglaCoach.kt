package com.juniordev.daniq.features.coach.domain.rules

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero

interface ReglaCoach {
    fun evaluar(contexto: ContextoFinanciero): Consejo?
}
