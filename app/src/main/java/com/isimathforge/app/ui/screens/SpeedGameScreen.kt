package com.isimathforge.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.isimathforge.app.data.CurriculumData
import com.isimathforge.app.data.QuestionEngine
import com.isimathforge.app.model.ForgeProgressState
import com.isimathforge.app.model.MathTrack
import com.isimathforge.app.utils.SoundHelper
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SpeedGameScreen(
    state: ForgeProgressState,
    onRecordSpeedRun: (Int, Int, Int?) -> Unit
) {
    var selectedTrack by remember { mutableStateOf<MathTrack?>(null) }
    var selectedBookId by remember { mutableStateOf<Int?>(null) }
    var running by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }
    var timeLeft by remember { mutableIntStateOf(60) }
    var hearts by remember { mutableIntStateOf(3) }
    var score by remember { mutableIntStateOf(0) }
    var combo by remember { mutableIntStateOf(0) }
    var maxCombo by remember { mutableIntStateOf(0) }
    var currentQ by remember { mutableStateOf(QuestionEngine.generateSpeedQuestion(null, null)) }
    var feedback by remember { mutableStateOf("") }

    LaunchedEffect(running) {
        while (running && timeLeft > 0 && hearts > 0) {
            delay(1000)
            timeLeft--
        }
        if (running && (timeLeft <= 0 || hearts <= 0)) {
            running = false
            finished = true
            onRecordSpeedRun(score, maxCombo, null)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Fast Learning Speed Arena",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.ExtraBold
        )

        if (!running) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedBookId == null && selectedTrack == null,
                    onClick = { selectedBookId = null; selectedTrack = null },
                    label = { Text("All 62 Ch") }
                )
                FilterChip(
                    selected = selectedBookId == null && selectedTrack == MathTrack.BASIC,
                    onClick = { selectedBookId = null; selectedTrack = MathTrack.BASIC },
                    label = { Text("Basic Math (25)") }
                )
                FilterChip(
                    selected = selectedBookId == null && selectedTrack == MathTrack.ISI,
                    onClick = { selectedBookId = null; selectedTrack = MathTrack.ISI },
                    label = { Text("ISI Math (37)") }
                )
                CurriculumData.books.forEach { b ->
                    FilterChip(
                        selected = selectedBookId == b.id,
                        onClick = { selectedBookId = b.id; selectedTrack = b.track },
                        label = { Text(b.shortTitle) }
                    )
                }
            }
        }

        if (!running && !finished) {
            Spacer(Modifier.height(16.dp))
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Rounded.Bolt, contentDescription = null, tint = Color(0xFFF59E0B), modifier = Modifier.size(56.dp))
                    Text("60-Second Rapid Fire", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                    Text(
                        "Mode: ${selectedBookId?.let { CurriculumData.getBook(it).title } ?: "All 25 ISI Chapters Mix"}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        "High Score: ${state.bestSpeedScore} • Best Combo: ${state.bestCombo}x",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.height(6.dp))
                    Button(onClick = {
                        timeLeft = 60
                        hearts = 3
                        score = 0
                        combo = 0
                        maxCombo = 0
                        feedback = ""
                        currentQ = QuestionEngine.generateSpeedQuestion(selectedBookId, null, track = selectedTrack)
                        finished = false
                        running = true
                    }) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Start Speed Blitz")
                    }
                }
            }
        } else if (finished) {
            Spacer(Modifier.height(16.dp))
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Time's Up!", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                    Text("Score: $score pts", style = MaterialTheme.typography.headlineSmall, color = Color(0xFFF59E0B), fontWeight = FontWeight.Bold)
                    Text("Max Combo: ${maxCombo}x • All-Time Best: ${maxOf(state.bestSpeedScore, score)}")
                    Button(onClick = {
                        timeLeft = 60
                        hearts = 3
                        score = 0
                        combo = 0
                        maxCombo = 0
                        feedback = ""
                        currentQ = QuestionEngine.generateSpeedQuestion(selectedBookId, null, track = selectedTrack)
                        finished = false
                        running = true
                    }) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Play Again")
                    }
                }
            }
        } else {
            val mult = when {
                combo >= 6 -> 4
                combo >= 4 -> 3
                combo >= 2 -> 2
                else -> 1
            }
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
                Text("$score pts (${mult}x)", fontWeight = FontWeight.Bold, color = Color(0xFFF59E0B))
            }

            Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        "Ch. ${currentQ.chapterId} • ${CurriculumData.getChapter(currentQ.chapterId).title}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(currentQ.prompt, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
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
                                if (combo >= 3) SoundHelper.playCombo(state.settings.soundEnabled) else SoundHelper.playCorrect(state.settings.soundEnabled)
                            } else {
                                combo = 0
                                hearts--
                                feedback = "✗ Correct: ${currentQ.options[currentQ.correctIndex]}"
                                SoundHelper.playWrong(state.settings.soundEnabled)
                            }
                            if (hearts > 0) {
                                currentQ = QuestionEngine.generateSpeedQuestion(selectedBookId, null, track = selectedTrack)
                            }
                        },
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Text(opt, modifier = Modifier.padding(16.dp), fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                }
            }
        }
    }
}
