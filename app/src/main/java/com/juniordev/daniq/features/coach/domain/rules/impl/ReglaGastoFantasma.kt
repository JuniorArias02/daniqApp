package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaGastoFantasma : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.llevaDiasSinRegistrar) {
            Consejo(
                "gasto_fantasma",
                "👻 ¿Sigues ahí?",
                "Llevas varios días sin anotar nada. O te volviste millonario de repente o me estás engañando...",
                TipoConsejo.INFORMATIVO,
                5
            )
        } else null
    }
}
