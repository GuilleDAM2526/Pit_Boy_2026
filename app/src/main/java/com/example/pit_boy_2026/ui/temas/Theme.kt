package com.example.pit_boy_2026.ui.temas

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = ColorAcento,
    onPrimary = FondoOscuro,
    secondary = ColorAcento,
    onSecondary = FondoOscuro,
    tertiary = ColorAcento,
    background = FondoOscuro,
    onBackground = ContenidoSobreOscuro,
    surface = SuperficieOscura,
    onSurface = ContenidoSobreOscuro
)

private val LightColorScheme = lightColorScheme(
    primary = ColorAcento,
    onPrimary = FondoOscuro,
    secondary = ColorAcento,
    onSecondary = FondoOscuro,
    tertiary = ColorAcento,
    background = FondoClaro,
    onBackground = ContenidoSobreClaro,
    surface = SuperficieClara,
    onSurface = ContenidoSobreClaro
)

@Composable
fun Pit_Boy_2026Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}