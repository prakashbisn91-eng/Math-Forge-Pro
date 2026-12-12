package com.isimathforge.app.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Restore
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.isimathforge.app.model.AccentTheme
import com.isimathforge.app.model.AppSettings
import com.isimathforge.app.model.ForgeProgressState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    state: ForgeProgressState,
    onUpdateSettings: (AppSettings) -> Unit,
    onExportJson: () -> String,
    onImportJson: (String) -> Boolean,
    onResetProgress: () -> Unit
) {
    val s = state.settings
    val clipboard = LocalClipboardManager.current
    var apiKeyText by remember(s.geminiApiKey) { mutableStateOf(s.geminiApiKey) }
    var importText by remember { mutableStateOf("") }
    var statusMsg by remember { mutableStateOf("") }
    var showResetDialog by remember { mutableStateOf(false) }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset All Progress?") },
            text = { Text("XP, streak, completed chapters aur Weak Spots clear ho jayenge. Sure?") },
            confirmButton = {
                TextButton(onClick = {
                    onResetProgress()
                    showResetDialog = false
                    statusMsg = "Progress reset complete."
                }) { Text("Reset", color = Color(0xFFEF4444)) }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) { Text("Cancel") }
            }
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("Settings & AI Engine", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
        }

        if (statusMsg.isNotEmpty()) {
            item {
                Text(statusMsg, color = Color(0xFF34D399), fontWeight = FontWeight.SemiBold)
            }
        }

        item {
            Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("AI Tutor Configuration", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    ToggleRow("Enable Live Gemini AI", s.useLiveGemini) {
                        onUpdateSettings(s.copy(useLiveGemini = it))
                    }
                    OutlinedTextField(
                        value = apiKeyText,
                        onValueChange = { apiKeyText = it },
                        label = { Text("Gemini API Key (Optional)") },
                        placeholder = { Text("AIza...") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            onUpdateSettings(s.copy(geminiApiKey = apiKeyText.trim()))
                            statusMsg = "Gemini API key saved!"
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Save AI Key")
                    }
                }
            }
        }

        item {
            Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Appearance & Learning", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    ToggleRow("Dark Mode", s.darkMode) { onUpdateSettings(s.copy(darkMode = it)) }
                    ToggleRow("Sound Chimes (Quiz & Blitz)", s.soundEnabled) { onUpdateSettings(s.copy(soundEnabled = it)) }
                    ToggleRow("Hinglish Friendly Labels", s.hinglishLabels) { onUpdateSettings(s.copy(hinglishLabels = it)) }

                    Text("Accent Theme", style = MaterialTheme.typography.labelMedium)
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AccentTheme.entries.forEach { theme ->
                            FilterChip(
                                selected = s.accentTheme == theme,
                                onClick = { onUpdateSettings(s.copy(accentTheme = theme)) },
                                label = { Text(theme.title) }
                            )
                        }
                    }

                    Text("Daily Practice Goal: ${s.dailyGoalQuestions} Qs", style = MaterialTheme.typography.labelMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(10, 20, 30, 50).forEach { goal ->
                            FilterChip(
                                selected = s.dailyGoalQuestions == goal,
                                onClick = { onUpdateSettings(s.copy(dailyGoalQuestions = goal)) },
                                label = { Text("$goal") }
                            )
                        }
                    }
                }
            }
        }

        item {
            Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Backup & Reset", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    OutlinedButton(
                        onClick = {
                            clipboard.setText(AnnotatedString(onExportJson()))
                            statusMsg = "Progress JSON copied to clipboard!"
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Rounded.ContentCopy, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Copy Progress Backup JSON")
                    }
                    OutlinedTextField(
                        value = importText,
                        onValueChange = { importText = it },
                        label = { Text("Paste Backup JSON to Restore") },
                        maxLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedButton(
                        onClick = {
                            val ok = onImportJson(importText)
                            statusMsg = if (ok) "Backup restored successfully!" else "Invalid backup JSON."
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Rounded.Restore, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Restore Backup")
                    }
                    OutlinedButton(
                        onClick = { showResetDialog = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Rounded.DeleteForever, contentDescription = null, tint = Color(0xFFEF4444))
                        Spacer(Modifier.width(6.dp))
                        Text("Reset All Progress", color = Color(0xFFEF4444))
                    }
                }
            }
        }

        item { Spacer(Modifier.height(16.dp)) }
    }
}

@Composable
private fun ToggleRow(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Switch(checked = checked, onCheckedChange = onChange)
    }
}
