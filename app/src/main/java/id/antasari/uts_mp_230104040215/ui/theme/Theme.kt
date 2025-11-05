package id.antasari.uts_mp_230104040215.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// 🎨 Palet Warna Light Mode (Modern Blue Theme)
private val LightColorScheme = lightColorScheme(
    primary = NavyBlue,
    onPrimary = White,
    secondary = LightBlue,
    onSecondary = Color.Black,
    background = White,
    onBackground = Color.Black,
    surface = White,
    onSurface = Color.Black,
    tertiary = BabyBlue
)

// 🌙 Palet Warna Dark Mode
private val DarkColorScheme = darkColorScheme(
    primary = BabyBlue,
    onPrimary = Color.Black,
    secondary = LightBlue,
    onSecondary = Color.Black,
    background = NavyBlue,
    onBackground = White,
    surface = NavyBlue,
    onSurface = White,
    tertiary = BabyBlue
)

@Composable
fun UTSMPTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
