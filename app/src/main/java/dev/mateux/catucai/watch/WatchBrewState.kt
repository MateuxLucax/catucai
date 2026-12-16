package dev.mateux.catucai.watch

import dev.mateux.catucai.model.BrewPhase
import dev.mateux.catucai.brew.StepState
import dev.mateux.catucai.model.BrewMode
import dev.mateux.catucai.model.RecipeStep

data class WatchBrewState(
    val beforeBrew: Boolean,
    val mode: BrewMode,
    val phase: BrewPhase,
    val weightGrams: Double,
    val flowGramsPerSecond: Double,
    val elapsedMs: Long,
    val guide: StepState?,
    val steps: List<RecipeStep>,
    val frenchPressRemoved: Boolean,
)
