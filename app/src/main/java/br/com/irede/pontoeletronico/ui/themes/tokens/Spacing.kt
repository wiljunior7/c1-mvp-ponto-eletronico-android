package br.com.irede.pontoeletronico.ui.themes.tokens

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * espaçamento:em grid 4/8dp.
 */
data class Spacing(
    val xs: Dp,
    val sm: Dp,
    val md: Dp,
    val lg: Dp,
    val xl: Dp,
)

val defaultSpacing =
    Spacing(
        xs = 4.dp,
        sm = 8.dp,
        md = 16.dp,
        lg = 24.dp,
        xl = 32.dp,
    )

val LocalSpacing =
    staticCompositionLocalOf<Spacing> {
        error("Nenhum Spacing provido. Envolva a UI em AppTheme { }.")
    }
