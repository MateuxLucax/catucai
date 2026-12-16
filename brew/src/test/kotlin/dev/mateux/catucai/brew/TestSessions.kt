package dev.mateux.catucai.brew

import dev.mateux.catucai.model.BrewLimits
import dev.mateux.catucai.model.BrewMode
import dev.mateux.catucai.model.Recipe
import dev.mateux.catucai.model.RecipeStep

internal fun testSession(
    mode: BrewMode,
    doseGrams: Double,
    targetRatio: Double,
    steps: List<RecipeStep> = emptyList(),
    targetMinMs: Long? = null,
    targetMaxMs: Long? = null,
    freeSteepMs: Long = BrewLimits.DEFAULT_STEEP_MS,
): BrewSession {
    val recipe = if (steps.isEmpty() && targetMinMs == null && targetMaxMs == null) null else Recipe(
        id = "test",
        name = "Test",
        mode = mode,
        method = "Test",
        doseGrams = doseGrams,
        targetRatio = targetRatio,
        targetMinMs = targetMinMs,
        targetMaxMs = targetMaxMs,
        steps = steps,
        createdAt = 0L,
        updatedAt = 0L,
    )
    return BrewPlan.create(mode, recipe, doseGrams, targetRatio, freeSteepMs).createSession()
}
