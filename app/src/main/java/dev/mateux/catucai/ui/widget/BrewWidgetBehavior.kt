package dev.mateux.catucai.ui.widget

import dev.mateux.catucai.model.BrewMode
import dev.mateux.catucai.ui.components.LauncherShortcut

internal fun shortcutForWidget(latestMode: BrewMode?): LauncherShortcut =
    latestMode?.let(LauncherShortcut::forMode) ?: LauncherShortcut.WIDGET_HOME
