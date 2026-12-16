package dev.mateux.catucai.ui.coffees

import dev.mateux.catucai.model.BagRecipeAdjustment
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BagRecipeAdjustmentOverridesTest {
    @Test
    fun aValueOverrideCounts() {
        assertTrue(BagRecipeAdjustment("bag", "recipe", grind = 9).overrides)
    }

    @Test
    fun tunedAloneCountsSoTheDetailKeepsItsMark() {
        assertTrue(BagRecipeAdjustment("bag", "recipe", tuned = true).overrides)
    }

    @Test
    fun anEmptyAdjustmentDoesNot() {
        assertFalse(BagRecipeAdjustment("bag", "recipe").overrides)
    }
}
