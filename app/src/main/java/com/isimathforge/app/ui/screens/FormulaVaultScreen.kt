package com.isimathforge.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.isimathforge.app.data.CurriculumData
import com.isimathforge.app.model.ForgeProgressState
import com.isimathforge.app.model.MathTrack

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormulaVaultScreen(state: ForgeProgressState) {
    var tab by remember { mutableIntStateOf(0) }
    var search by remember { mutableStateOf("") }
    var trackFilter by remember { mutableStateOf<MathTrack?>(null) }

    Column(modifier = Modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = tab) {
            Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Master Formulas (${CurriculumData.chapters.size})") })
            Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("Weak Spots (${state.weakSpots.size})") })
        }

        if (tab == 0) {
            val filtered = CurriculumData.chapters.filter { ch ->
                (trackFilter == null || ch.track == trackFilter) &&
                    (search.isBlank() ||
                        ch.title.contains(search, ignoreCase = true) ||
                        ch.keyFormulas.any { it.contains(search, ignoreCase = true) })
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Search formula, theorem, chapter...") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = trackFilter == null,
                        onClick = { trackFilter = null },
                        label = { Text("All (62)") }
                    )
                    FilterChip(
                        selected = trackFilter == MathTrack.BASIC,
                        onClick = { trackFilter = MathTrack.BASIC },
                        label = { Text("Basic (25)") }
                    )
                    FilterChip(
                        selected = trackFilter == MathTrack.ISI,
                        onClick = { trackFilter = MathTrack.ISI },
                        label = { Text("ISI (37)") }
                    )
                }
                LazyColumn(
                    contentPadding = PaddingValues(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filtered, key = { it.id }) { ch ->
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    "${ch.track.badge} • Ch. ${ch.displayNumber}: ${ch.title}",
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                ch.keyFormulas.forEach { f ->
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(f, modifier = Modifier.padding(8.dp), fontSize = 12.sp, fontWeight = FontWeight.Medium)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (state.weakSpots.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("No Weak Spots Yet!", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color(0xFF34D399))
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Jab bhi Practice Quiz me koi question galat hoga, wo automatically yahan save ho jayega revision ke liye.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(state.weakSpots, key = { it.id + it.prompt }) { ws ->
                        val chLabel = if (ws.chapterId > 100) "ISI Ch. ${ws.chapterId - 100}" else "Basic Ch. ${ws.chapterId}"
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text(chLabel, fontWeight = FontWeight.Bold, color = Color(0xFFEF4444), fontSize = 12.sp)
                                    Text(
                                        "Correct: ${ws.options.getOrElse(ws.correctIndex) { "" }}",
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF34D399),
                                        fontSize = 12.sp
                                    )
                                }
                                Text(ws.prompt, fontWeight = FontWeight.SemiBold)
                                Text(ws.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }
    }
}
