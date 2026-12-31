package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val AcademicLightColorScheme = lightColorScheme(
    primary = NavyPrimary,
    onPrimary = PureWhite,
    primaryContainer = NavyContainer,
    onPrimaryContainer = OnNavyContainer,
    secondary = HydroAccent,
    onSecondary = PureWhite,
    secondaryContainer = HydroContainer,
    onSecondaryContainer = OnHydroContainer,
    tertiary = BadgeNumericalFg,
    onTertiary = PureWhite,
    tertiaryContainer = BadgeNumericalBg,
    onTertiaryContainer = BadgeNumericalFg,
    background = PureWhite,
    onBackground = SlateDark,
    surface = PureWhite,
    onSurface = SlateDark,
    surfaceVariant = SlateSurface,
    onSurfaceVariant = SlateBody,
    surfaceContainerLowest = PureWhite,
    surfaceContainerLow = SlateSurface,
    surfaceContainer = SlateSurfaceAlt,
    outline = SlateBorder,
    outlineVariant = SlateBorder,
    error = ForceVectorColor,
    onError = PureWhite
)

private val AcademicShapes = Shapes(
    small = RoundedCornerShape(6.dp),
    medium = RoundedCornerShape(10.dp),
    large = RoundedCornerShape(14.dp),
    extraLarge = RoundedCornerShape(20.dp)
)

@Composable
fun FluidMechTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = true
            controller.isAppearanceLightNavigationBars = true
        }
    }

    MaterialTheme(
        colorScheme = AcademicLightColorScheme,
        typography = AppTypography,
        shapes = AcademicShapes,
        content = content
    )
}
