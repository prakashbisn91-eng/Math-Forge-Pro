package com.isimathforge.app.model

import kotlinx.serialization.Serializable

@Serializable
enum class MathTrack(val title: String, val badge: String, val subtitle: String) {
    BASIC("Basic Math", "BASIC", "Foundation • 7 Books • 25 Chapters"),
    ISI("ISI Math", "ISI MASTER", "B.Stat & B.Math • 6 Phases • 37 Chapters")
}

@Serializable
enum class PriorityTag(val label: String) {
    ESSENTIAL("ESSENTIAL"),
    IMPORTANT("IMPORTANT"),
    SUPPLEMENTARY("SUPPLEMENTARY")
}

@Serializable
enum class AccentTheme(val title: String) {
    COSMIC("Cosmic Indigo"),
    EMERALD("Emerald Matrix"),
    AMBER("Solar Gold"),
    CRIMSON("Crimson Pulse")
}

data class MathBook(
    val id: Int,
    val title: String,
    val shortTitle: String,
    val subtitle: String,
    val accentHex: Long,
    val chapterIds: List<Int>,
    val track: MathTrack = MathTrack.BASIC
)

data class PracticeQuestion(
    val id: String,
    val chapterId: Int,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val isSpeedFriendly: Boolean = true
)

data class NoteBlock(
    val type: String, // OVERVIEW, THEOREM, INTUITION, EXAMPLE, PROOF, TRAP, EXERCISE
    val heading: String,
    val body: String
)

data class MathChapter(
    val id: Int,
    val bookId: Int,
    val title: String,
    val prerequisites: String,
    val higherMathRole: String,
    val priority: PriorityTag,
    val hours: Int,
    val conceptSummary: String,
    val keyFormulas: List<String>,
    val workedExample: String,
    val commonMistake: String,
    val isiTip: String,
    val curatedQuestions: List<PracticeQuestion>,
    val track: MathTrack = MathTrack.BASIC,
    val displayNumber: Int = id,
    val notesAssetPath: String = ""
) {
    fun resolvedNotesAssetPath(): String =
        if (notesAssetPath.isNotBlank()) notesAssetPath
        else if (track == MathTrack.BASIC) "notes/basic_ch_%02d.txt".format(displayNumber)
        else "notes/isi_ch_%02d.txt".format(displayNumber)
}

@Serializable
data class WeakSpotItem(
    val id: String,
    val chapterId: Int,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

@Serializable
data class ChatMsg(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val modeTag: String = "Offline ISI Engine"
)

@Serializable
data class AppSettings(
    val darkMode: Boolean = true,
    val accentTheme: AccentTheme = AccentTheme.COSMIC,
    val soundEnabled: Boolean = true,
    val hinglishLabels: Boolean = true,
    val dailyGoalQuestions: Int = 20,
    val useLiveGemini: Boolean = false,
    val geminiApiKey: String = ""
)

@Serializable
data class ForgeProgressState(
    val xp: Int = 0,
    val totalAnswered: Int = 0,
    val totalCorrect: Int = 0,
    val todayAnswered: Int = 0,
    val bestSpeedScore: Int = 0,
    val bestCombo: Int = 0,
    val streakDays: Int = 1,
    val lastActiveDay: String = "",
    val completedChapters: Set<Int> = emptySet(),
    val chapterCorrectCounts: Map<Int, Int> = emptyMap(),
    val chapterBestSpeed: Map<Int, Int> = emptyMap(),
    val weakSpots: List<WeakSpotItem> = emptyList(),
    val settings: AppSettings = AppSettings()
)
