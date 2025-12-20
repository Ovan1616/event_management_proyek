package com.example.uas_mobile_app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val NavyColorScheme = lightColorScheme(
    primary = NavyBlue,
    secondary = DarkBlue,
    background = LightBlueBackground,
    surface = Color.White,

    onPrimary = OnPrimaryWhite,
    onSecondary = OnPrimaryWhite,
    onBackground = OnBackgroundDark,
    onSurface = OnBackgroundDark
)

@Composable
fun UASMobileAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = NavyColorScheme,
        typography = Typography,
        content = content
    )
}
