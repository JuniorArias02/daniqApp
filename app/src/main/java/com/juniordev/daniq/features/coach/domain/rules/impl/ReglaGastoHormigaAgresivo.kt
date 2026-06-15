package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaGastoHormigaAgresivo : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.totalMovimientosMes > 40) {
            Consejo(
                "hormiga_agresiva",
                "🐜 Hormiguero Humano",
                "Tienes tantos gastos pequeños que ya perdí la cuenta. Esos 'detallitos' son los que hacen que tu billetera llore por las noches.",
                TipoConsejo.ADVERTENCIA,
                8
            )
        } else null
    }
}
