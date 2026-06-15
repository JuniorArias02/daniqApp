package com.juniordev.daniq.features.coach.domain.engine

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach
import com.juniordev.daniq.features.coach.domain.rules.impl.ReglaSaldoBajo
import javax.inject.Inject

class RuleEngine @Inject constructor(){
    private val reglas: List<ReglaCoach> = listOf(
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaSaldoBajo(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaDespilfarro(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaAhorradorConstante(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaFondoEmergencia(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaFelicitacionIngresos(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaBalanceSaludable(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaFinDeMesExtremo(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaSinIngresos(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaPeligroFinDeSemana(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaGastoHormiga(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaAhorroPotencial(),
        // --- 20 Nuevas Reglas de Personalidad ---
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaGastoLujoso(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaTacañoExtremo(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaGastoHormigaAgresivo(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaRicoPobre(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaMotivadorRaro(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaComidaAfuera(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaGastoFantasma(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaPaydayParty(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaViernesDeBotella(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaInflacionRealista(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaAhorroJubilacion(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaMetaLejana(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaIngresoExtra(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaPresupuestoAgotado(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaRandomCompliment(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaLunesDeGanar(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaVisionario(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaMiedoAlExito(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaGastoNocturno(),
        com.juniordev.daniq.features.coach.domain.rules.impl.ReglaDomingoDeResaca()
    )

    fun obtenerMejorConsejo(contexto: ContextoFinanciero): Consejo {

        val consejoAplicables = reglas.mapNotNull { it.evaluar(contexto) }

        return consejoAplicables.maxByOrNull { it.prioridad } ?: Consejo (
            id = "bienvenida",
            titulo = "✨ ¡Hola, soy Daniq!",
            mensaje = "¡Qué alegría tenerte aquí! Estoy listo para ser tu guía financiero. Empieza registrando un ingreso o un bolsillo para que podamos ponernos manos a la obra. ¡Juntos haremos que tu dinero rinda más! 🚀",
            tipo = TipoConsejo.MOTIVADOR,
            prioridad = 0
        )
    }

}

