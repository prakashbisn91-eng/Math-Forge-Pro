package com.isimathforge.app.data

import com.isimathforge.app.model.AppSettings
import com.isimathforge.app.model.MathTrack
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object AiTutorService {

    suspend fun askTutor(query: String, settings: AppSettings): Pair<String, String> {
        val clean = query.trim()
        if (clean.isEmpty()) return "Apna math doubt likho — main step-by-step solve karunga!" to "Offline ISI Engine"

        if (settings.useLiveGemini && settings.geminiApiKey.isNotBlank()) {
            val live = callGemini(clean, settings.geminiApiKey.trim())
            if (live != null) return live to "Live Gemini AI"
        }
        return offlineReply(clean) to "Offline ISI Engine"
    }

    private suspend fun callGemini(prompt: String, apiKey: String): String? = withContext(Dispatchers.IO) {
        try {
            val endpoint = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=$apiKey"
            val conn = (URL(endpoint).openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                connectTimeout = 12000
                readTimeout = 20000
                doOutput = true
                setRequestProperty("Content-Type", "application/json")
            }
            val systemPrompt = "You are ISI MathForge Pro Tutor for Indian ISI B.Stat/B.Math aspirants. Explain clearly in crisp English/Hinglish with step-by-step math, exact formulas, and an ISI exam tip. Question: $prompt"
            val body = JSONObject().apply {
                put("contents", JSONArray().put(
                    JSONObject().put("parts", JSONArray().put(
                        JSONObject().put("text", systemPrompt)
                    ))
                ))
            }
            conn.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }
            if (conn.responseCode in 200..299) {
                val raw = conn.inputStream.bufferedReader().readText()
                val root = JSONObject(raw)
                val candidates = root.optJSONArray("candidates") ?: return@withContext null
                if (candidates.length() == 0) return@withContext null
                val parts = candidates.getJSONObject(0).getJSONObject("content").getJSONArray("parts")
                parts.getJSONObject(0).optString("text", "").takeIf { it.isNotBlank() }
            } else null
        } catch (_: Exception) {
            null
        }
    }

    fun offlineReply(query: String): String {
        val q = query.lowercase()
        val matched = CurriculumData.chapters.maxByOrNull { ch ->
            var score = 0
            val hay = "${ch.title} ${ch.conceptSummary} ${ch.keyFormulas.joinToString(" ")}".lowercase()
            q.split(Regex("\\W+")).filter { it.length >= 3 }.forEach { word ->
                if (hay.contains(word)) score += 3
            }
            if (q.contains("isi") && ch.track == MathTrack.ISI) score += 2
            if (q.contains("basic") && ch.track == MathTrack.BASIC) score += 2
            if (q.contains("ch ${ch.displayNumber}") || q.contains("chapter ${ch.displayNumber}")) score += 15
            score
        }

        val bestScore = matched?.let { ch ->
            var s = 0
            val hay = "${ch.title} ${ch.conceptSummary} ${ch.keyFormulas.joinToString(" ")}".lowercase()
            q.split(Regex("\\W+")).filter { it.length >= 3 }.forEach { w -> if (hay.contains(w)) s += 3 }
            if (q.contains("ch ${ch.displayNumber}") || q.contains("chapter ${ch.displayNumber}")) s += 15
            s
        } ?: 0

        if (matched != null && bestScore >= 3) {
            val tag = if (matched.track == MathTrack.BASIC) "Basic Math" else "ISI Math"
            return buildString {
                appendLine("[$tag • Chapter ${matched.displayNumber}] ${matched.title}")
                appendLine()
                appendLine("Core Concept:")
                appendLine(matched.conceptSummary)
                appendLine()
                appendLine("Key Formulas:")
                matched.keyFormulas.forEach { appendLine("• $it") }
                appendLine()
                appendLine("Worked Example:")
                appendLine(matched.workedExample)
                appendLine()
                appendLine("ISI Exam Tip: ${matched.isiTip}")
            }.trim()
        }

        return buildString {
            appendLine("ISI MathForge Pro v2.0 Offline Tutor Ready (62 Chapters)!")
            appendLine("Ask about any Basic Math (25 Ch) or ISI Math (37 Ch) topic:")
            appendLine("• 'Explain AM-GM and Cauchy-Schwarz'")
            appendLine("• 'How does Fermat Little Theorem work?'")
            appendLine("• 'King Property in definite integration'")
            appendLine("• 'Derangements and Stars & Bars'")
            appendLine("• 'Cayley-Hamilton theorem matrices'")
            appendLine()
            appendLine("Tip: Settings me apna Gemini API Key daal kar Live Gemini AI bhi enable kar sakte ho!")
        }.trim()
    }
}
