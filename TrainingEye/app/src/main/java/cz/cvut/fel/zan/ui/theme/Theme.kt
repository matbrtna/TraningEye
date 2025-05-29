package cz.cvut.fel.zan.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF4A90E2),       // jemně modrá (hlavní barva)
    secondary = Color(0xFF50E3C2),     // tyrkysová
    tertiary = Color(0xFFFFA07A),      // lososová

    background = Color(0xFFEAEEEE),    // světlé šedé pozadí (zachováno)
    surface = Color(0xFFF6D296),       // teplá písková (zachováno)

    onPrimary = Color.White,           // text na modré
    onSecondary = Color.Black,         // text na tyrkysové
    onTertiary = Color.Black,          // text na lososové
    onBackground = Color(0xFF1C1B1F),  // text na pozadí
    onSurface = Color(0xFF1C1B1F)
)

@Composable
fun TrainingEyeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme
//        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
//            val context = LocalContext.current
//            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
//        }




    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}