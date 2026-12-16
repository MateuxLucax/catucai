package dev.mateux.catucai

import android.app.Application

open class CatucaiApplication : Application() {
    open val debugHooks: DebugHooks = object : DebugHooks {}
    val container: AppContainer by lazy { AppContainer(this) }
}
