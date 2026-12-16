package dev.mateux.catucai

class DebugCatucaiApplication : CatucaiApplication() {
    override val debugHooks: DebugHooks = DebugScaleHooks()
}
