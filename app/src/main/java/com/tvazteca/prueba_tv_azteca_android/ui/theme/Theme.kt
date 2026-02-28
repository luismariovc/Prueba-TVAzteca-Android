package com.tvazteca.prueba_tv_azteca_android.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Teal,
    secondary = Coral,
    tertiary = Amber,
    surfaceVariant = SoftViolet.copy(alpha = Dimens.alphaSurfaceVariantDark),
    primaryContainer = Teal.copy(alpha = Dimens.alphaContainerTint),
    secondaryContainer = Coral.copy(alpha = Dimens.alphaContainerTint)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF00897B),
    secondary = Coral,
    tertiary = Amber,
    surfaceVariant = Mint.copy(alpha = Dimens.alphaBorderFilm),
    primaryContainer = Teal.copy(alpha = Dimens.alphaPrimaryContainerLight),
    secondaryContainer = Peach.copy(alpha = Dimens.alphaBorderFilm)
)

@Composable
fun TvAztecaAndroidTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}