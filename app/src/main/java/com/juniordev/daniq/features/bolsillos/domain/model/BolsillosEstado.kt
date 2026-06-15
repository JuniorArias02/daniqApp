package com.juniordev.daniq.features.bolsillos.domain.model

import com.juniordev.daniq.features.bolsillos.domain.model.BolsilloUI

data class BolsillosEstado(
    val listaBolsillos: List<BolsilloUI> = emptyList()
)
