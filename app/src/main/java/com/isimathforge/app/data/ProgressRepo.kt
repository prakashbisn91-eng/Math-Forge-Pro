package com.isimathforge.app.data

import android.content.Context
import com.isimathforge.app.model.AppSettings
import com.isimathforge.app.model.ForgeProgressState
import com.isimathforge.app.model.PracticeQuestion
import com.isimathforge.app.model.WeakSpotItem
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.time.LocalDate

class ProgressRepo(context: Context) {

    private val prefs = context.getSharedPreferences("isi_mathforge_v1", Context.MODE_PRIVATE)
    private val json = Json { ignoreUnknownKeys = true; prettyPrint = true; encodeDefaults = true }

    companion object {
        private const val KEY_STATE = "forge_state_json"
    }

    fun load(): ForgeProgressState {
        val raw = prefs.getString(KEY_STATE, null) ?: return ForgeProgressState(lastActiveDay = today())
        return try {
            val loaded = json.decodeFromString<ForgeProgressState>(raw)
            syncDailyCounters(loaded)
        } catch (_: Exception) {
            ForgeProgressState(lastActiveDay = today())
        }
    }

    fun save(state: ForgeProgressState) {
        prefs.edit().putString(KEY_STATE, json.encodeToString(state)).apply()
    }

    fun exportJson(state: ForgeProgressState): String = json.encodeToString(state)

    fun importJson(raw: String): ForgeProgressState? {
        return try {
            val parsed = json.decodeFromString<ForgeProgressState>(raw)
            save(parsed)
            parsed
        } catch (_: Exception) {
            null
        }
    }

    fun reset(): ForgeProgressState {
        val fresh = ForgeProgressState(lastActiveDay = today())
        save(fresh)
        return fresh
    }

    fun recordAnswer(
        current: ForgeProgressState,
        question: PracticeQuestion,
        isCorrect: Boolean,
        xpBonus: Int = 10
    ): ForgeProgressState {
        val synced = syncDailyCounters(current)
        val chCount = (synced.chapterCorrectCounts[question.chapterId] ?: 0) + if (isCorrect) 1 else 0
        val newCounts = synced.chapterCorrectCounts + (question.chapterId to chCount)
        val newCompleted = if (chCount >= 5) synced.completedChapters + question.chapterId else synced.completedChapters
        val newWeakSpots = if (isCorrect) {
            synced.weakSpots.filterNot { it.prompt == question.prompt }
        } else {
            val exists = synced.weakSpots.any { it.prompt == question.prompt }
            if (exists) synced.weakSpots else (listOf(
                WeakSpotItem(
                    id = question.id,
                    chapterId = question.chapterId,
                    prompt = question.prompt,
                    options = question.options,
                    correctIndex = question.correctIndex,
                    explanation = question.explanation
                )
            ) + synced.weakSpots).take(50)
        }
        val updated = synced.copy(
            xp = synced.xp + if (isCorrect) xpBonus else 2,
            totalAnswered = synced.totalAnswered + 1,
            totalCorrect = synced.totalCorrect + if (isCorrect) 1 else 0,
            todayAnswered = synced.todayAnswered + 1,
            completedChapters = newCompleted,
            chapterCorrectCounts = newCounts,
            weakSpots = newWeakSpots
        )
        save(updated)
        return updated
    }

    fun recordSpeedRun(
        current: ForgeProgressState,
        score: Int,
        maxCombo: Int,
        chapterId: Int?
    ): ForgeProgressState {
        val synced = syncDailyCounters(current)
        val newChapterSpeed = if (chapterId != null) {
            val prev = synced.chapterBestSpeed[chapterId] ?: 0
            synced.chapterBestSpeed + (chapterId to maxOf(prev, score))
        } else synced.chapterBestSpeed
        val updated = synced.copy(
            xp = synced.xp + (score / 2).coerceAtLeast(10),
            bestSpeedScore = maxOf(synced.bestSpeedScore, score),
            bestCombo = maxOf(synced.bestCombo, maxCombo),
            chapterBestSpeed = newChapterSpeed
        )
        save(updated)
        return updated
    }

    fun markChapterComplete(current: ForgeProgressState, chapterId: Int): ForgeProgressState {
        val next = if (chapterId in current.completedChapters) {
            current.completedChapters - chapterId
        } else {
            current.completedChapters + chapterId
        }
        val updated = current.copy(completedChapters = next)
        save(updated)
        return updated
    }

    fun updateSettings(current: ForgeProgressState, settings: AppSettings): ForgeProgressState {
        val updated = current.copy(settings = settings)
        save(updated)
        return updated
    }

    private fun today(): String = LocalDate.now().toString()

    private fun syncDailyCounters(state: ForgeProgressState): ForgeProgressState {
        val now = today()
        if (state.lastActiveDay == now) return state
        val yesterday = LocalDate.now().minusDays(1).toString()
        val nextStreak = if (state.lastActiveDay == yesterday) state.streakDays + 1 else 1
        return state.copy(
            lastActiveDay = now,
            todayAnswered = 0,
            streakDays = nextStreak
        )
    }
}
