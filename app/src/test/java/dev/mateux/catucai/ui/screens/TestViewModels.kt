package dev.mateux.catucai.ui.screens

import android.os.SystemClock
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import dev.mateux.catucai.brew.BrewSuggestions
import dev.mateux.catucai.brewSuggestions
import dev.mateux.catucai.brew.RatingNext
import dev.mateux.catucai.data.diagnostics.CaptureWriter
import dev.mateux.catucai.data.local.BagRecipeAdjustmentRepository
import dev.mateux.catucai.data.local.BrewDatabase
import dev.mateux.catucai.data.local.BrewRepository
import dev.mateux.catucai.data.local.CoffeeBagRepository
import dev.mateux.catucai.data.local.RecipeRepository
import dev.mateux.catucai.data.local.SettingsStore
import dev.mateux.catucai.data.scale.ScaleSource
import dev.mateux.catucai.model.Brew
import dev.mateux.catucai.ui.AppViewModels
import dev.mateux.catucai.ui.analytics.AnalyticsViewModel
import dev.mateux.catucai.ui.brew.BrewViewModel
import dev.mateux.catucai.ui.brews.BrewDetailViewModel
import dev.mateux.catucai.ui.brews.BrewRatingViewModel
import dev.mateux.catucai.ui.brews.BrewSuggestionViewModel
import dev.mateux.catucai.ui.brews.BrewsViewModel
import dev.mateux.catucai.ui.coffees.CoffeeAdjustmentViewModel
import dev.mateux.catucai.ui.coffees.CoffeeBagDetailViewModel
import dev.mateux.catucai.ui.coffees.CoffeeBagsViewModel
import dev.mateux.catucai.ui.coffees.CoffeeEditorViewModel
import dev.mateux.catucai.ui.home.HomeViewModel
import dev.mateux.catucai.ui.onboarding.OnboardingViewModel
import dev.mateux.catucai.ui.recipes.RecipeEditorViewModel
import dev.mateux.catucai.ui.recipes.RecipesViewModel
import dev.mateux.catucai.ui.server.ServerViewModel
import dev.mateux.catucai.ui.settings.CaptureViewModel
import dev.mateux.catucai.ui.settings.ScaleStatusViewModel
import dev.mateux.catucai.ui.settings.SettingsViewModel

internal fun testViewModels(
    scale: ScaleSource,
    db: BrewDatabase,
    settings: SettingsStore,
    diagnostics: CaptureWriter,
    checkServer: suspend (String, String) -> Unit,
    localNetwork: suspend (String) -> Boolean,
    brews: BrewRepository = BrewRepository(db.brews()),
    recipes: RecipeRepository = RecipeRepository(db.recipes()),
    suggestions: BrewSuggestions = brewSuggestions(recipes, BagRecipeAdjustmentRepository(db.bagRecipeAdjustments())),
    ratingNext: suspend (Brew) -> RatingNext = { RatingNext.CLOSE },
    diagnosticsAvailable: Boolean = true,
    onboardingDone: () -> Unit = {},
    clock: () -> Long = SystemClock::elapsedRealtime,
    wallClock: () -> Long = System::currentTimeMillis,
): AppViewModels {
    val bags = CoffeeBagRepository(db.coffeeBags())
    val adjustments = BagRecipeAdjustmentRepository(db.bagRecipeAdjustments())
    return AppViewModels(
        factory = viewModelFactory {
            initializer { HomeViewModel(scale, brews = brews, bags = bags.bags, clock = clock, wallClock = wallClock) }
            initializer { OnboardingViewModel(scale, onboardingDone) }
            initializer { ScaleStatusViewModel(scale) }
            initializer { SettingsViewModel(settings.guide, settings.ratingReminder, settings.analytics, settings.brew) }
            initializer { CaptureViewModel(diagnostics, settings.diagnostics, available = diagnosticsAvailable) }
            initializer { RecipesViewModel(recipes, brews.brews, settings.brew::setLastRecipeId) }
            initializer { AnalyticsViewModel(brews, bags.bags, settings.analytics, wallClock) }
            initializer { CoffeeBagsViewModel(bags, adjustments = adjustments, brews = brews.brews) }
            initializer { BrewsViewModel(brews, bags.bags, settings.sync.syncStatus) {} }
            initializer { ServerViewModel(settings.server, settings.sync, checkServer, {}, {}, localNetwork = localNetwork) }
        },
        brew = { mode ->
            BrewViewModel(
                mode, scale, brews, settings.brew, settings.guide, settings.ratingReminder, recipes, bags, adjustments,
                clock = clock, wallClock = wallClock,
            )
        },
        brewDetail = { id -> BrewDetailViewModel(id, brews, recipes = recipes) },
        brewRating = { id -> BrewRatingViewModel(id, brews, bags, next = ratingNext) },
        brewSuggestion = { id -> BrewSuggestionViewModel(id, brews, bags, suggestions, adjustments) },
        coffeeBag = { id -> CoffeeBagDetailViewModel(id, bags, brews, recipes, adjustments) },
        coffeeEditor = { state, form -> CoffeeEditorViewModel(state, form) },
        coffeeAdjustment = { target -> CoffeeAdjustmentViewModel(target, bags, recipes, adjustments) },
        recipeEditor = { target -> RecipeEditorViewModel(target, recipes) },
    )
}
