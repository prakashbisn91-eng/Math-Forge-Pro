package com.isimathforge.app.data

import android.content.Context
import com.isimathforge.app.model.MathChapter
import com.isimathforge.app.model.NoteBlock

object NotesLoader {
    private val cache = mutableMapOf<Int, List<NoteBlock>>()

    fun loadChapterNotes(context: Context, chapter: MathChapter): List<NoteBlock> {
        cache[chapter.id]?.let { return it }
        val parsed = try {
            val raw = context.assets.open(chapter.resolvedNotesAssetPath())
                .bufferedReader(Charsets.UTF_8)
                .use { it.readText() }
            parseBlocks(raw)
        } catch (_: Exception) {
            listOf(
                NoteBlock(
                    type = "OVERVIEW",
                    heading = "Chapter ${chapter.displayNumber}: ${chapter.title}",
                    body = chapter.conceptSummary
                )
            )
        }
        cache[chapter.id] = parsed
        return parsed
    }

    fun parseBlocks(raw: String): List<NoteBlock> {
        val result = mutableListOf<NoteBlock>()
        val parts = raw.split("@@SECTION@@")
        for (part in parts) {
            val trimmed = part.trim()
            if (trimmed.isEmpty()) continue
            val firstNewline = trimmed.indexOf('\n')
            val headerLine = if (firstNewline >= 0) trimmed.substring(0, firstNewline).trim() else trimmed
            val body = if (firstNewline >= 0) trimmed.substring(firstNewline + 1).trim() else ""
            val sep = headerLine.indexOf("@@")
            val type = if (sep >= 0) headerLine.substring(0, sep).trim() else "OVERVIEW"
            val heading = if (sep >= 0) headerLine.substring(sep + 2).trim() else headerLine
            if (heading.isNotEmpty() || body.isNotEmpty()) {
                result.add(NoteBlock(type = type, heading = heading, body = body))
            }
        }
        return result
    }
}
