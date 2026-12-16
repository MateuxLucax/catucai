package dev.mateux.catucai.data.exporter

import dev.mateux.catucai.model.BrewMode
import org.junit.Assert.assertEquals
import org.junit.Test

class BrewModeContractTest {
    @Test
    fun everyModeHasAnExplicitContractValue() {
        assertEquals(
            mapOf(
                BrewMode.FILTER to "filter",
                BrewMode.ESPRESSO to "espresso",
                BrewMode.FRENCH_PRESS to "french_press",
            ),
            BrewMode.entries.associateWith { it.toContractValue() },
        )
    }
}
