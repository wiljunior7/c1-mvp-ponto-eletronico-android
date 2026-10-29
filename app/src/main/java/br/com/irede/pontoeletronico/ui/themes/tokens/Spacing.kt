package br.com.irede.pontoeletronico.ui.themes.tokens

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * CONTRATO de espacamento: escala de gaps, paddings e ritmo visual.
 * Valores baseados na escala de spacing do Figma (MVP Ponto Eletronico).
 */
@Immutable
data class Spacing(
    val spacing2: Dp = 2.dp,
    val spacing4: Dp = 4.dp,
    val spacing8: Dp = 8.dp,
    val spacing12: Dp = 12.dp,
    val spacing16: Dp = 16.dp,
    val spacing20: Dp = 20.dp,
    val spacing24: Dp = 24.dp,
    val spacing32: Dp = 32.dp,
    // Aliases para compatibilidade
    val xs: Dp = spacing4,
    val sm: Dp = spacing8,
    val md: Dp = spacing16,
    val lg: Dp = spacing24,
    val xl: Dp = spacing32,
)

/** Default do sistema; a marca pode sobrescrever se quiser. */
val defaultSpacing = Spacing()

val LocalSpacing =
    staticCompositionLocalOf<Spacing> {
        error("Nenhum Spacing provido. Envolva a UI em AppTheme { }.")
    }
