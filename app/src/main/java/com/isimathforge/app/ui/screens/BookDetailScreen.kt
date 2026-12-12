package com.isimathforge.app.ui.screens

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.isimathforge.app.data.CurriculumData
import com.isimathforge.app.model.ForgeProgressState
import com.isimathforge.app.model.MathChapter
import com.isimathforge.app.model.PriorityTag

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookDetailScreen(
    bookId: Int,
    state: ForgeProgressState,
    onBack: () -> Unit,
    onOpenChapter: (Int) -> Unit
) {
    val book = CurriculumData.getBook(bookId)
    val chapters = CurriculumData.getChaptersForBook(bookId)
    val accent = Color(book.accentHex)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(book.shortTitle, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text(
                            book.subtitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { pad ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = accent.copy(alpha = 0.14f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (state.settings.hinglishLabels)
                            "Har chapter me 3 modes hain: Concept + Practice Quiz + Fast Learning Game!"
                        else
                            "Tap any chapter to open Concept Notes, Practice Quiz, and 60s Speed Blitz.",
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = accent,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            items(chapters) { ch ->
                ChapterRowCard(
                    chapter = ch,
                    accent = accent,
                    isDone = ch.id in state.completedChapters,
                    solvedCount = state.chapterCorrectCounts[ch.id] ?: 0,
                    bestSpeed = state.chapterBestSpeed[ch.id] ?: 0,
                    onClick = { onOpenChapter(ch.id) }
                )
            }
        }
    }
}

@Composable
private fun ChapterRowCard(
    chapter: MathChapter,
    accent: Color,
    isDone: Boolean,
    solvedCount: Int,
    bestSpeed: Int,
    onClick: () -> Unit
) {
    val priorityColor = when (chapter.priority) {
        PriorityTag.ESSENTIAL -> Color(0xFFEF4444)
        PriorityTag.IMPORTANT -> Color(0xFF38BDF8)
        PriorityTag.SUPPLEMENTARY -> Color(0xFF94A3B8)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(accent.copy(alpha = 0.18f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("C${chapter.id}", color = accent, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(chapter.title, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Text(
                        "Prereq: ${chapter.prerequisites} • ${chapter.higherMathRole}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (isDone) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = "Mastered", tint = Color(0xFF34D399))
                } else {
                    Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(shape = RoundedCornerShape(8.dp), color = priorityColor.copy(alpha = 0.16f)) {
                    Text(
                        chapter.priority.label,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = priorityColor
                    )
                }
                Surface(shape = RoundedCornerShape(8.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
                    Text(
                        "${chapter.hours}h",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Text(
                    text = "Solved: $solvedCount • Blitz: $bestSpeed",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
