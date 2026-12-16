package dev.mateux.catucai.ui.components

import java.util.Locale

internal fun wholeGrams(value: Double, locale: Locale): String = String.format(locale, "%.0f", value)
