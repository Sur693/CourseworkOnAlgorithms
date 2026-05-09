package com.example.courseworkonalgorithms.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = darkColorScheme(
    // Акцент
    primary          = GreenPrimary,    // кнопка Вычислить, активные рёбра
    onPrimary        = TextPrimary,     // текст поверх зелёной кнопки

    // Фоны и поверхности
    background       = BackgroundDark,  // основной фон
    onBackground     = TextPrimary,     //  весь основной текст

    surface          = SurfaceDark,     // арточки
    onSurface        = TextPrimary,

    surfaceVariant   = CellDark,        // клетки матрицы, кнопки +/−
    onSurfaceVariant = TextSecondary,   // подсказки

    // Ошибки
    error            = ErrorRed,        // Граф несвязен, отрицательные числа
    onError          = TextPrimary,
)

@Composable
fun CourseworkOnAlgorithmsTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography  = Typography,
        content     = content
    )
}
