package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaAhorroJubilacion : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.saldoTotal > 2000) {
            Consejo(
                "futuro_lejano",
                "🧓 Pensando a futuro",
                "Ese saldo acumulado se ve bien. Recuerda que no siempre serás joven, guarda algo para tu 'yo' del futuro.",
                TipoConsejo.INFORMATIVO,
                5
            )
        } else null
    }
}
