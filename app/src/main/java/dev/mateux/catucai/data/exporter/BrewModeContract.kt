package dev.mateux.catucai.data.exporter

import dev.mateux.catucai.model.BrewMode

internal fun BrewMode.toContractValue(): String = when (this) {
    BrewMode.ESPRESSO -> "espresso"
    BrewMode.FILTER -> "filter"
    BrewMode.FRENCH_PRESS -> "french_press"
}
