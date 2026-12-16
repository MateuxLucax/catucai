package dev.mateux.catucai.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModelProvider
import dev.mateux.catucai.model.BrewMode
import dev.mateux.catucai.ui.brew.BrewViewModel
import dev.mateux.catucai.ui.brews.BrewDetailViewModel
import dev.mateux.catucai.ui.brews.BrewRatingViewModel
import dev.mateux.catucai.ui.brews.BrewSuggestionViewModel
import dev.mateux.catucai.ui.coffees.BagForm
import dev.mateux.catucai.ui.coffees.CoffeeAdjustmentViewModel
import dev.mateux.catucai.ui.coffees.CoffeeBagDetailViewModel
import dev.mateux.catucai.ui.coffees.CoffeeEditorViewModel
import dev.mateux.catucai.ui.recipes.RecipeEditorViewModel

class AppViewModels(
    val factory: ViewModelProvider.Factory,
    val brew: (BrewMode) -> BrewViewModel,
    val brewDetail: (String) -> BrewDetailViewModel,
    val brewRating: (String) -> BrewRatingViewModel,
    val brewSuggestion: (String) -> BrewSuggestionViewModel,
    val coffeeBag: (String) -> CoffeeBagDetailViewModel,
    val coffeeEditor: (SavedStateHandle, BagForm) -> CoffeeEditorViewModel,
    val coffeeAdjustment: (CoffeeAdjustmentViewModel.Target) -> CoffeeAdjustmentViewModel,
    val recipeEditor: (RecipeEditorViewModel.Target) -> RecipeEditorViewModel,
    val watchBrew: (BrewViewModel) -> AutoCloseable = { AutoCloseable {} },
)
