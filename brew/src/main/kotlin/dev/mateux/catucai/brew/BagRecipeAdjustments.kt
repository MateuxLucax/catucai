package dev.mateux.catucai.brew

import dev.mateux.catucai.model.BagRecipeAdjustment
import dev.mateux.catucai.model.Recipe

fun bagRecipeAdjustment(
    bagId: String,
    recipe: Recipe,
    grind: Int?,
    waterTempCelsius: Int?,
    doseGrams: Double,
    tuned: Boolean,
) = BagRecipeAdjustment(
    bagId = bagId,
    recipeId = recipe.id,
    grind = grind.takeIf { it != recipe.grind },
    waterTempCelsius = waterTempCelsius.takeIf { it != recipe.waterTempCelsius },
    doseGrams = doseGrams.takeIf { it != recipe.doseGrams },
    tuned = tuned,
)
