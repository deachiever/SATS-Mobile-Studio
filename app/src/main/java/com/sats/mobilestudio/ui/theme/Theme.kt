package com.sats.mobilestudio.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

val SatsPrimary = Color(0xFF38BDF8)
val SatsSecondary = Color(0xFF818CF8)
val SatsEmerald = Color(0xFF34D399)
val SatsGold = Color(0xFFFBBF24)
val SatsBackground = Color(0xFF0A0F1C)
val SatsSurface = Color(0xFF111A2E)
val SatsSurfaceVariant = Color(0xFF19243B)
val SatsOutline = Color(0xFF283652)

// Semantic aliases retained across existing UI screens
val PocketOrange = SatsPrimary
val PocketBlue = SatsSecondary
val PocketGreen = SatsEmerald
val PocketBackground = SatsBackground
val PocketSurface = SatsSurface
val PocketSurfaceVariant = SatsSurfaceVariant
val PocketOutline = SatsOutline

private val DarkColors = darkColorScheme(
    primary = SatsPrimary,
    onPrimary = Color(0xFF041C2C),
    primaryContainer = Color(0xFF0C3452),
    onPrimaryContainer = Color(0xFFD6F2FF),
    secondary = SatsSecondary,
    onSecondary = Color(0xFF0E1445),
    tertiary = SatsEmerald,
    onTertiary = Color(0xFF003824),
    background = SatsBackground,
    onBackground = Color(0xFFE6EDF6),
    surface = SatsSurface,
    onSurface = Color(0xFFE6EDF6),
    surfaceVariant = SatsSurfaceVariant,
    onSurfaceVariant = Color(0xFF98A6BD),
    outline = SatsOutline,
    outlineVariant = Color(0xFF324260),
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF0369A1),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE0F2FE),
    onPrimaryContainer = Color(0xFF072F49),
    secondary = Color(0xFF4338CA),
    onSecondary = Color(0xFFFFFFFF),
    tertiary = Color(0xFF059669),
    onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFFF5F8FC),
    onBackground = Color(0xFF111827),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF111827),
    surfaceVariant = Color(0xFFE8EFF8),
    onSurfaceVariant = Color(0xFF4B5563),
    outline = Color(0xFFCBD5E1),
    outlineVariant = Color(0xFFD8E1EC),
)

enum class AppThemeMode { SYSTEM, DARK, LIGHT }

@Composable
fun SatsMobileStudioTheme(themeMode: AppThemeMode = AppThemeMode.SYSTEM, content: @Composable () -> Unit) {
    val isDark = when (themeMode) {
        AppThemeMode.DARK -> true
        AppThemeMode.LIGHT -> false
        AppThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = !isDark
            insetsController.isAppearanceLightNavigationBars = !isDark
        }
    }

    MaterialTheme(
        colorScheme = if (isDark) DarkColors else LightColors,
        content = content,
    )
}

@Composable
fun PocketTheme(themeMode: AppThemeMode = AppThemeMode.SYSTEM, content: @Composable () -> Unit) {
    SatsMobileStudioTheme(themeMode = themeMode, content = content)
}
