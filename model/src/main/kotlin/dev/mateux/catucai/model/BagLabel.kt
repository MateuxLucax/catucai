package dev.mateux.catucai.model

data class LabelLine(val text: String, val height: Float)

data class BagLabelReading(
    val weightGrams: Double? = null,
    val roastedAt: Long? = null,
    val tastingNotes: List<String> = emptyList(),
    val roaster: String? = null,
    val candidates: List<String> = emptyList(),
)
