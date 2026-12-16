package dev.mateux.catucai.ui.settings

import androidx.lifecycle.ViewModel
import dev.mateux.catucai.data.local.AnalyticsPrefs
import dev.mateux.catucai.data.local.BrewPrefs
import dev.mateux.catucai.data.local.GuidePrefs
import dev.mateux.catucai.data.local.RatingReminderPrefs
import dev.mateux.catucai.data.local.VibrationTarget
import dev.mateux.catucai.model.BrewMode
import dev.mateux.catucai.brew.PrepStep

class SettingsViewModel(
    private val guide: GuidePrefs,
    private val ratingReminder: RatingReminderPrefs,
    private val analytics: AnalyticsPrefs,
    private val brew: BrewPrefs,
) : ViewModel() {
    var guideVibration: Boolean
        get() = guide.guideVibration
        set(value) {
            guide.guideVibration = value
        }

    var guideVibrationOn: VibrationTarget
        get() = guide.guideVibrationOn
        set(value) {
            guide.guideVibrationOn = value
        }

    var guideSound: Boolean
        get() = guide.guideSound
        set(value) {
            guide.guideSound = value
        }

    var ratingReminderDelayMinutes: Int
        get() = ratingReminder.ratingReminderDelayMinutes
        set(value) { ratingReminder.ratingReminderDelayMinutes = value }

    var bedtimeMinutes: Int
        get() = analytics.bedtimeMinutes
        set(value) { analytics.bedtimeMinutes = value }

    fun hiddenPrepSteps(mode: BrewMode): Set<String> = brew.hiddenPrepSteps(mode)

    fun setPrepStepShown(mode: BrewMode, step: PrepStep, shown: Boolean) {
        if (!step.optional) return
        val hidden = brew.hiddenPrepSteps(mode)
        brew.setHiddenPrepSteps(mode, if (shown) hidden - step.name else hidden + step.name)
    }
}
