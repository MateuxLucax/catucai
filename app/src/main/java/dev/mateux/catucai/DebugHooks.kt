package dev.mateux.catucai

import android.content.Context
import dev.mateux.catucai.ui.theme.ChromeExperiment
import android.content.Intent
import android.os.Bundle
import dev.mateux.catucai.data.scale.ScaleSource
import dev.mateux.catucai.data.label.LabelRecognizer
import kotlinx.coroutines.CoroutineScope

class ScaleSetup(val source: ScaleSource, val clock: () -> Long)

interface DebugHooks {
    fun prepare(intent: Intent, savedInstanceState: Bundle?) = Unit
    fun createScale(context: Context, scope: CoroutineScope): ScaleSetup? = null
    fun createLabelRecognizer(context: Context): LabelRecognizer? = null
    fun onActivityCreate(container: AppContainer) = Unit
    fun chromeExperiment(context: Context): ChromeExperiment? = null
}
