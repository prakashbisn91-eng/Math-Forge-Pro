package com.isimathforge.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.isimathforge.app.model.AccentTheme

@Composable
fun MathForgeTheme(
    darkMode: Boolean,
    accentTheme: AccentTheme,
    content: @Composable () -> Unit
) {
    val primary = when (accentTheme) {
        AccentTheme.COSMIC -> Color(0xFF818CF8)
        AccentTheme.EMERALD -> Color(0xFF34D399)
        AccentTheme.AMBER -> Color(0xFFFBBF24)
        AccentTheme.CRIMSON -> Color(0xFFFB7185)
    }
    val secondary = when (accentTheme) {
        AccentTheme.COSMIC -> Color(0xFF38BDF8)
        AccentTheme.EMERALD -> Color(0xFF2DD4BF)
        AccentTheme.AMBER -> Color(0xFFF97316)
        AccentTheme.CRIMSON -> Color(0xFFC084FC)
    }

    val colors = if (darkMode) {
        darkColorScheme(
            primary = primary,
            onPrimary = Color(0xFF090D16),
            secondary = secondary,
            background = Color(0xFF0B1020),
            onBackground = Color(0xFFF1F5F9),
            surface = Color(0xFF131A2E),
            onSurface = Color(0xFFF1F5F9),
            surfaceVariant = Color(0xFF1C2541),
            onSurfaceVariant = Color(0xFFCBD5E1),
            error = Color(0xFFEF4444)
        )
    } else {
        lightColorScheme(
            primary = when (accentTheme) {
                AccentTheme.COSMIC -> Color(0xFF4F46E5)
                AccentTheme.EMERALD -> Color(0xFF059669)
                AccentTheme.AMBER -> Color(0xFFD97706)
                AccentTheme.CRIMSON -> Color(0xFFE11D48)
            },
            onPrimary = Color.White,
            secondary = secondary,
            background = Color(0xFFF8FAFC),
            onBackground = Color(0xFF0F172A),
            surface = Color.White,
            onSurface = Color(0xFF0F172A),
            surfaceVariant = Color(0xFFE2E8F0),
            onSurfaceVariant = Color(0xFF475569),
            error = Color(0xFFDC2626)
        )
    }

    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}
