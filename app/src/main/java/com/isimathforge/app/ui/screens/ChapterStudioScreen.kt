package com.isimathforge.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.isimathforge.app.data.CurriculumData
import com.isimathforge.app.data.NotesLoader
import com.isimathforge.app.data.QuestionEngine
import com.isimathforge.app.model.ForgeProgressState
import com.isimathforge.app.model.MathChapter
import com.isimathforge.app.model.NoteBlock
import com.isimathforge.app.model.PracticeQuestion
import com.isimathforge.app.utils.SoundHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterStudioScreen(
    chapterId: Int,
    state: ForgeProgressState,
    onBack: () -> Unit,
    onRecordAnswer: (PracticeQuestion, Boolean, Int) -> Unit,
    onRecordSpeedRun: (Int, Int, Int?) -> Unit,
    onToggleComplete: (Int) -> Unit
) {
    val chapter = CurriculumData.getChapter(chapterId)
    val isCompleted = chapterId in state.completedChapters
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Concept Notes", "Practice", "Fast Game")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "${chapter.track.badge} • Ch. ${chapter.displayNumber}: ${chapter.title}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            maxLines = 1
                        )
                        Text(
                            "${chapter.priority.label} • ${chapter.hours}h • Solved: ${state.chapterCorrectCounts[chapterId] ?: 0}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { onToggleComplete(chapterId) }) {
                        Icon(
                            Icons.Rounded.CheckCircle,
                            contentDescription = "Mark Complete",
                            tint = if (isCompleted) Color(0xFF34D399) else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        }
    ) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
        ) {
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { idx, label ->
                    Tab(
                        selected = selectedTab == idx,
                        onClick = { selectedTab = idx },
                        text = { Text(label, fontWeight = FontWeight.Bold) }
                    )
                }
            }

            when (selectedTab) {
                0 -> ConceptTab(
                    chapter = chapter,
                    isCompleted = isCompleted,
                    onGoPractice = { selectedTab = 1 },
                    onGoGame = { selectedTab = 2 },
                    onToggleComplete = { onToggleComplete(chapterId) }
                )
                1 -> PracticeTab(
                    chapterId = chapterId,
                    soundEnabled = state.settings.soundEnabled,
                    onRecordAnswer = onRecordAnswer
                )
                2 -> ChapterSpeedGameTab(
                    chapter = chapter,
                    soundEnabled = state.settings.soundEnabled,
                    bestScore = state.chapterBestSpeed[chapterId] ?: 0,
                    onRecordSpeedRun = onRecordSpeedRun
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ConceptTab(
    chapter: MathChapter,
    isCompleted: Boolean,
    onGoPractice: () -> Unit,
    onGoGame: () -> Unit,
    onToggleComplete: () -> Unit
) {
    val context = LocalContext.current
    var noteBlocks by remember(chapter.id) { mutableStateOf<List<NoteBlock>>(emptyList()) }
    var isLoading by remember(chapter.id) { mutableStateOf(true) }
    var searchQuery by remember(chapter.id) { mutableStateOf("") }
    var activeFilter by remember(chapter.id) { mutableStateOf("ALL") }

    LaunchedEffect(chapter.id) {
        isLoading = true
        noteBlocks = withContext(Dispatchers.IO) {
            NotesLoader.loadChapterNotes(context, chapter)
        }
        isLoading = false
    }

    val filterOptions = listOf(
        "ALL" to "All Notes",
        "THEOREM" to "Concepts & Formulas",
        "EXAMPLE" to "Worked Examples",
        "PROOF" to "Proofs",
        "TRAP" to "Exam Traps",
        "EXERCISE" to "Exercises"
    )

    val filteredBlocks = remember(noteBlocks, searchQuery, activeFilter) {
        val q = searchQuery.trim().lowercase()
        noteBlocks.filter { block ->
            val typeOk = when (activeFilter) {
                "ALL" -> true
                "THEOREM" -> block.type == "THEOREM" || block.type == "OVERVIEW" || block.type == "INTUITION"
                else -> block.type == activeFilter
            }
            val queryOk = q.isEmpty() ||
                block.heading.lowercase().contains(q) ||
                block.body.lowercase().contains(q)
            typeOk && queryOk
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Quick Formula & ISI Strategy Box
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                        Text(
                            text = "Quick Formulas & ISI Tip (Ch. ${chapter.displayNumber})",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    chapter.keyFormulas.forEach { formula ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = formula,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 12.sp
                            )
                        }
                    }
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = Color(0xFFF59E0B), modifier = Modifier.size(16.dp))
                        Text(
                            text = "ISI Tip: ${chapter.isiTip}",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(Icons.Rounded.Warning, contentDescription = null, tint = Color(0xFFEF4444), modifier = Modifier.size(16.dp))
                        Text(
                            text = "Watch Out: ${chapter.commonMistake}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // In-Chapter Search & PDF Section Filter
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Complete PDF Textbook Notes (${noteBlocks.size} Sections)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold
                )
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    placeholder = { Text("Search examples, theorems, formulas...") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Clear")
                            }
                        }
                    }
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(filterOptions) { (key, label) ->
                        FilterChip(
                            selected = activeFilter == key,
                            onClick = { activeFilter = key },
                            label = { Text(label, fontSize = 12.sp) }
                        )
                    }
                }
            }
        }

        if (isLoading) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        } else if (filteredBlocks.isEmpty()) {
            item {
                Card(shape = RoundedCornerShape(14.dp)) {
                    Text(
                        text = "No matching note sections found. Try clearing the search filter.",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        } else {
            itemsIndexed(filteredBlocks, key = { idx, b -> "${chapter.id}_${idx}_${b.type}" }) { _, block ->
                PdfNoteBlockCard(block)
            }
        }

        // Bottom Action Controls
        item {
            Spacer(Modifier.height(6.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onGoPractice,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Practice Quiz", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = onGoGame,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Rounded.Bolt, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("60s Blitz", fontWeight = FontWeight.Bold)
                    }
                }
                OutlinedButton(
                    onClick = onToggleComplete,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(
                        Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = if (isCompleted) Color(0xFF34D399) else MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (isCompleted) "Chapter Mastered ✓ (Tap to Unmark)" else "Mark Chapter as Mastered",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun PdfNoteBlockCard(block: NoteBlock) {
    val (accent, badgeLabel) = when (block.type) {
        "THEOREM" -> Color(0xFF38BDF8) to "CONCEPT / THEOREM"
        "INTUITION" -> Color(0xFF14B8A6) to "PLAIN-ENGLISH INTUITION"
        "EXAMPLE" -> Color(0xFF10B981) to "WORKED EXAMPLE"
        "PROOF" -> Color(0xFFA855F7) to "UGB PROOF"
        "TRAP" -> Color(0xFFEF4444) to "EXAM TRAP / WARNING"
        "EXERCISE" -> Color(0xFFF59E0B) to "PRACTICE / EXERCISES"
        else -> Color(0xFF6366F1) to "TEXTBOOK OVERVIEW"
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = accent.copy(alpha = 0.16f)
            ) {
                Text(
                    text = badgeLabel,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = accent
                )
            }
            if (block.heading.isNotBlank()) {
                Text(
                    text = block.heading,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            if (block.body.isNotBlank()) {
                Text(
                    text = block.body,
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 22.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.92f)
                )
            }
        }
    }
}

@Composable
private fun PracticeTab(
    chapterId: Int,
    soundEnabled: Boolean,
    onRecordAnswer: (PracticeQuestion, Boolean, Int) -> Unit
) {
    var seed by remember(chapterId) { mutableStateOf(System.currentTimeMillis()) }
    val questions = remember(chapterId, seed) { QuestionEngine.getPracticeSet(chapterId, 8, seed) }
    var currentIndex by remember(seed) { mutableIntStateOf(0) }
    var selectedOption by remember(seed, currentIndex) { mutableStateOf<Int?>(null) }
    var sessionScore by remember(seed) { mutableIntStateOf(0) }

    if (currentIndex >= questions.size) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Practice Set Complete!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.height(10.dp))
            Text(
                "Score: $sessionScore / ${questions.size}",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "Wrong answers automatically saved to Weak Spots for revision.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(20.dp))
            Button(onClick = { seed = System.currentTimeMillis() }) {
                Icon(Icons.Rounded.Refresh, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("Generate New Unlimited Drill")
            }
        }
        return
    }

    val q = questions[currentIndex]
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Question ${currentIndex + 1} / ${questions.size}", fontWeight = FontWeight.Bold)
                Text("Correct: $sessionScore", color = Color(0xFF34D399), fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { (currentIndex + 1).toFloat() / questions.size },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(6.dp))
            )
        }

        item {
            Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Text(
                    text = q.prompt,
                    modifier = Modifier.padding(18.dp),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        items(q.options.size) { idx ->
            val optText = q.options[idx]
            val answered = selectedOption != null
            val isCorrectOpt = idx == q.correctIndex
            val isChosen = idx == selectedOption

            val borderColor = when {
                !answered -> MaterialTheme.colorScheme.surfaceVariant
                isCorrectOpt -> Color(0xFF34D399)
                isChosen -> Color(0xFFEF4444)
                else -> MaterialTheme.colorScheme.surfaceVariant
            }
            val bgColor = when {
                !answered -> MaterialTheme.colorScheme.surface
                isCorrectOpt -> Color(0xFF34D399).copy(alpha = 0.16f)
                isChosen -> Color(0xFFEF4444).copy(alpha = 0.16f)
                else -> MaterialTheme.colorScheme.surface
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = !answered) {
                        selectedOption = idx
                        val right = idx == q.correctIndex
                        if (right) {
                            sessionScore++
                            SoundHelper.playCorrect(soundEnabled)
                        } else {
                            SoundHelper.playWrong(soundEnabled)
                        }
                        onRecordAnswer(q, right, 12)
                    },
                shape = RoundedCornerShape(14.dp),
                color = bgColor,
                border = BorderStroke(1.5.dp, borderColor)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${'A' + idx}.",
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(optText, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                }
            }
        }

        if (selectedOption != null) {
            item {
                val wasRight = selectedOption == q.correctIndex
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (wasRight) Color(0xFF34D399).copy(alpha = 0.14f) else Color(0xFFEF4444).copy(alpha = 0.14f)
                    )
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = if (wasRight) "Correct! +12 XP" else "Not quite — Saved to Weak Spots",
                            fontWeight = FontWeight.Bold,
                            color = if (wasRight) Color(0xFF34D399) else Color(0xFFEF4444)
                        )
                        Text("Step-by-step: ${q.explanation}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            item {
                Button(
                    onClick = {
                        currentIndex++
                        selectedOption = null
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (currentIndex + 1 < questions.size) "Next Question" else "View Summary")
                }
            }
        }
    }
}

@Composable
private fun ChapterSpeedGameTab(
    chapter: MathChapter,
    soundEnabled: Boolean,
    bestScore: Int,
    onRecordSpeedRun: (Int, Int, Int?) -> Unit
) {
    var running by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }
    var timeLeft by remember { mutableIntStateOf(60) }
    var hearts by remember { mutableIntStateOf(3) }
    var score by remember { mutableIntStateOf(0) }
    var combo by remember { mutableIntStateOf(0) }
    var maxCombo by remember { mutableIntStateOf(0) }
    var currentQ by remember { mutableStateOf(QuestionEngine.generateSpeedQuestion(null, chapter.id)) }
    var feedback by remember { mutableStateOf("") }

    LaunchedEffect(running) {
        while (running && timeLeft > 0 && hearts > 0) {
            delay(1000)
            timeLeft--
        }
        if (running && (timeLeft <= 0 || hearts <= 0)) {
            running = false
            finished = true
            onRecordSpeedRun(score, maxCombo, chapter.id)
        }
    }

    if (!running && !finished) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Rounded.Bolt, contentDescription = null, tint = Color(0xFFF59E0B), modifier = Modifier.size(64.dp))
            Spacer(Modifier.height(12.dp))
            Text("Chapter ${chapter.id} Speed Blitz", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.height(6.dp))
            Text(
                "60 seconds • 3 Hearts • Build x2 / x3 / x4 Combos for fast neural recall!",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(8.dp))
            Text("Chapter Best: $bestScore pts", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(22.dp))
            Button(onClick = {
                timeLeft = 60
                hearts = 3
                score = 0
                combo = 0
                maxCombo = 0
                feedback = ""
                currentQ = QuestionEngine.generateSpeedQuestion(null, chapter.id)
                finished = false
                running = true
            }) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("Launch 60s Fast Game")
            }
        }
        return
    }

    if (finished) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Blitz Complete!", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.height(12.dp))
            Text("Score: $score", style = MaterialTheme.typography.headlineSmall, color = Color(0xFFF59E0B), fontWeight = FontWeight.Bold)
            Text("Max Combo: ${maxCombo}x", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(20.dp))
            Button(onClick = {
                timeLeft = 60
                hearts = 3
                score = 0
                combo = 0
                maxCombo = 0
                feedback = ""
                currentQ = QuestionEngine.generateSpeedQuestion(null, chapter.id)
                finished = false
                running = true
            }) {
                Icon(Icons.Rounded.Refresh, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("Play Again")
            }
        }
        return
    }

    val mult = when {
        combo >= 6 -> 4
        combo >= 4 -> 3
        combo >= 2 -> 2
        else -> 1
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row {
                repeat(3) { i ->
                    Icon(
                        if (i < hearts) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        contentDescription = null,
                        tint = Color(0xFFEF4444),
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
            Text("⏱ ${timeLeft}s", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = if (timeLeft <= 10) Color(0xFFEF4444) else MaterialTheme.colorScheme.primary)
            Text("Score: $score (${mult}x)", fontWeight = FontWeight.Bold, color = Color(0xFFF59E0B))
        }

        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = currentQ.prompt,
                modifier = Modifier.padding(18.dp),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        if (feedback.isNotEmpty()) {
            Text(feedback, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.SemiBold)
        }

        currentQ.options.forEachIndexed { idx, opt ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        if (idx == currentQ.correctIndex) {
                            combo++
                            maxCombo = maxOf(maxCombo, combo)
                            val gain = 10 * mult
                            score += gain
                            feedback = "✓ +$gain pts (Combo $combo!)"
                            if (combo >= 3) SoundHelper.playCombo(soundEnabled) else SoundHelper.playCorrect(soundEnabled)
                        } else {
                            combo = 0
                            hearts--
                            feedback = "✗ Ans: ${currentQ.options[currentQ.correctIndex]}"
                            SoundHelper.playWrong(soundEnabled)
                        }
                        if (hearts > 0) {
                            currentQ = QuestionEngine.generateSpeedQuestion(null, chapter.id)
                        }
                    },
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Text(
                    text = opt,
                    modifier = Modifier.padding(16.dp),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
            }
        }
    }
}
