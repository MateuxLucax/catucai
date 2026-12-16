package dev.mateux.catucai.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf

val LocalWallClock = staticCompositionLocalOf<() -> Long> { System::currentTimeMillis }
