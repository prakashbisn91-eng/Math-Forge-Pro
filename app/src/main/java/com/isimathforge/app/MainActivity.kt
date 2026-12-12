package com.isimathforge.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.isimathforge.app.data.ProgressRepo
import com.isimathforge.app.ui.screens.AiTutorScreen
import com.isimathforge.app.ui.screens.BookDetailScreen
import com.isimathforge.app.ui.screens.ChapterStudioScreen
import com.isimathforge.app.ui.screens.FormulaVaultScreen
import com.isimathforge.app.ui.screens.HomeScreen
import com.isimathforge.app.ui.screens.SettingsScreen
import com.isimathforge.app.ui.screens.SpeedGameScreen
import com.isimathforge.app.ui.theme.MathForgeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repo = ProgressRepo(applicationContext)
        setContent {
            MathForgeRoot(repo)
        }
    }
}

private data class NavDest(val label: String, val icon: ImageVector)

@Composable
private fun MathForgeRoot(repo: ProgressRepo) {
    var state by remember { mutableStateOf(repo.load()) }
    var activeTab by remember { mutableIntStateOf(0) }
    var selectedBookId by remember { mutableStateOf<Int?>(null) }
    var selectedChapterId by remember { mutableStateOf<Int?>(null) }

    val navItems = listOf(
        NavDest("Books", Icons.Rounded.MenuBook),
        NavDest("Blitz", Icons.Rounded.Bolt),
        NavDest("AI Tutor", Icons.Rounded.AutoAwesome),
        NavDest("Vault", Icons.Rounded.Functions),
        NavDest("Settings", Icons.Rounded.Settings)
    )

    MathForgeTheme(
        darkMode = state.settings.darkMode,
        accentTheme = state.settings.accentTheme
    ) {
        if (selectedChapterId != null) {
            ChapterStudioScreen(
                chapterId = selectedChapterId!!,
                state = state,
                onBack = { selectedChapterId = null },
                onRecordAnswer = { q, ok, xp -> state = repo.recordAnswer(state, q, ok, xp) },
                onRecordSpeedRun = { sc, mc, ch -> state = repo.recordSpeedRun(state, sc, mc, ch) },
                onToggleComplete = { chId -> state = repo.markChapterComplete(state, chId) }
            )
        } else if (selectedBookId != null) {
            BookDetailScreen(
                bookId = selectedBookId!!,
                state = state,
                onBack = { selectedBookId = null },
                onOpenChapter = { chId -> selectedChapterId = chId }
            )
        } else {
            Scaffold(
                bottomBar = {
                    NavigationBar {
                        navItems.forEachIndexed { idx, item ->
                            NavigationBarItem(
                                selected = activeTab == idx,
                                onClick = { activeTab = idx },
                                icon = { Icon(item.icon, contentDescription = item.label) },
                                label = { Text(item.label) }
                            )
                        }
                    }
                }
            ) { pad ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(pad)
                ) {
                    when (activeTab) {
                        0 -> HomeScreen(
                            state = state,
                            onOpenBook = { selectedBookId = it },
                            onOpenSpeedGame = { activeTab = 1 },
                            onOpenFormulas = { activeTab = 3 }
                        )
                        1 -> SpeedGameScreen(
                            state = state,
                            onRecordSpeedRun = { sc, mc, ch -> state = repo.recordSpeedRun(state, sc, mc, ch) }
                        )
                        2 -> AiTutorScreen(settings = state.settings)
                        3 -> FormulaVaultScreen(state = state)
                        4 -> SettingsScreen(
                            state = state,
                            onUpdateSettings = { state = repo.updateSettings(state, it) },
                            onExportJson = { repo.exportJson(state) },
                            onImportJson = { raw ->
                                val restored = repo.importJson(raw)
                                if (restored != null) {
                                    state = restored
                                    true
                                } else false
                            },
                            onResetProgress = { state = repo.reset() }
                        )
                    }
                }
            }
        }
    }
}
