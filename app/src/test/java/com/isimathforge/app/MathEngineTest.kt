package com.isimathforge.app

import com.isimathforge.app.data.AiTutorService
import com.isimathforge.app.data.CurriculumData
import com.isimathforge.app.data.NotesLoader
import com.isimathforge.app.data.QuestionEngine
import com.isimathforge.app.model.MathTrack
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class MathEngineTest {

    @Test
    fun curriculumHasBothTracksAndAll62Chapters() {
        assertEquals(7, CurriculumData.booksForTrack(MathTrack.BASIC).size)
        assertEquals(25, CurriculumData.chaptersForTrack(MathTrack.BASIC).size)
        assertEquals(6, CurriculumData.booksForTrack(MathTrack.ISI).size)
        assertEquals(37, CurriculumData.chaptersForTrack(MathTrack.ISI).size)
        assertEquals(13, CurriculumData.books.size)
        assertEquals(62, CurriculumData.chapters.size)
        assertEquals(62, CurriculumData.chapters.map { it.id }.toSet().size)
    }

    @Test
    fun everyChapterGeneratesValidPracticeAndSpeedQuestions() {
        val rng = Random(42)
        for (ch in CurriculumData.chapters) {
            assertTrue("Ch ${ch.id} should have curated questions", ch.curatedQuestions.isNotEmpty())
            assertTrue("Ch ${ch.id} should have formulas", ch.keyFormulas.isNotEmpty())
            val practice = QuestionEngine.getPracticeSet(ch.id, count = 6, seed = 42L + ch.id)
            assertEquals(6, practice.size)
            for (q in practice) {
                assertEquals("Ch ${ch.id} option count", 4, q.options.size)
                assertTrue("Ch ${ch.id} valid index", q.correctIndex in 0..3)
                assertTrue("Ch ${ch.id} prompt non-blank", q.prompt.isNotBlank())
            }
            val speedQ = QuestionEngine.generateSpeedQuestion(null, ch.id, rng)
            assertEquals(4, speedQ.options.size)
            assertTrue(speedQ.correctIndex in 0..3)
        }
    }

    @Test
    fun notesParserHandlesStructuredBlocksCleanly() {
        val sample = """
            @@SECTION@@OVERVIEW@@Chapter 1 Overview
            Intro text here.

            @@SECTION@@EXAMPLE@@Worked Example 1
            Step 1: Solve x + 1 = 3 => x = 2.

            @@SECTION@@TRAP@@Exam Trap
            Never divide by zero!
        """.trimIndent()
        val blocks = NotesLoader.parseBlocks(sample)
        assertEquals(3, blocks.size)
        assertEquals("OVERVIEW", blocks[0].type)
        assertEquals("EXAMPLE", blocks[1].type)
        assertEquals("TRAP", blocks[2].type)
    }

    @Test
    fun offlineTutorMatchesBothBasicAndIsiChapters() {
        val basicResp = AiTutorService.offlineReply("Explain BODMAS and sign rules")
        assertTrue(basicResp.contains("Basic Math"))
        val isiResp = AiTutorService.offlineReply("Explain Fermat Little Theorem and Euler totient")
        assertTrue(isiResp.contains("ISI Math"))
    }
}
