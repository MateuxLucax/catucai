package dev.mateux.catucai.ui.brew

import dev.mateux.catucai.data.local.BagRecipeAdjustmentRepository
import dev.mateux.catucai.data.local.BrewPrefs
import dev.mateux.catucai.data.local.BrewRepository
import dev.mateux.catucai.data.local.CoffeeBagRepository
import dev.mateux.catucai.data.local.GuidePrefs
import dev.mateux.catucai.data.local.RatingReminderPrefs
import dev.mateux.catucai.data.local.RecipeRepository
import dev.mateux.catucai.data.scale.ReplayScaleSource
import dev.mateux.catucai.model.BrewMode
import dev.mateux.catucai.ui.FakeBagRecipeAdjustmentDao
import dev.mateux.catucai.ui.FakeBrewDao
import dev.mateux.catucai.ui.FakeCoffeeBagDao
import dev.mateux.catucai.ui.FakePreferences
import dev.mateux.catucai.ui.FakeRecipeDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.File

@OptIn(ExperimentalCoroutinesApi::class)
class ReplayedEspressoTest {
    private val dispatcher = StandardTestDispatcher()

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun theSyntheticShotIsSavedWithItsNumbers() = TestScope(dispatcher).runTest {
        Dispatchers.setMain(dispatcher)
        val lines = File("src/test/resources/sessions/synthetic-espresso.jsonl").readLines()
        val scale = ReplayScaleSource(backgroundScope, lines)
        val dao = FakeBrewDao()
        val vm = BrewViewModel(BrewMode.ESPRESSO, scale, BrewRepository(dao), BrewPrefs(FakePreferences()), GuidePrefs(FakePreferences()), RatingReminderPrefs(FakePreferences()), RecipeRepository(FakeRecipeDao()), CoffeeBagRepository(FakeCoffeeBagDao()), BagRecipeAdjustmentRepository(FakeBagRecipeAdjustmentDao()), clock = { currentTime })
        scale.start()
        vm.begin()
        vm.setDose(18.0)
        vm.ready()
        advanceTimeBy(48_000)

        val brew = vm.uiState.value.saved!!
        assertEquals(36.0, brew.yieldGrams, 0.5)
        assertEquals(24.5, brew.durationMs / 1000.0, 1.0)
        assertEquals(2.0, brew.ratio, 0.05)
        assertEquals(1, dao.brews.value.size)
        vm.end()
    }
}
