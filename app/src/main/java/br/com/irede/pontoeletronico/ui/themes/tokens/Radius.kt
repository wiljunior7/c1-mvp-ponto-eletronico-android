package br.com.irede.pontoeletronico.ui.themes.tokens

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * CONTRATO de arredondamento: escala de raios de canto.
 * Valores baseados na escala de radius do Figma (MVP Ponto Eletronico).
 * radiusFull (100.dp) serve para formas totalmente arredondadas (pilulas).
 */
@Immutable
data class Radius(
    val radius2: Dp = 2.dp,
    val radius10: Dp = 10.dp,
    val radius12: Dp = 12.dp,
    val radius15: Dp = 15.dp,
    val radius20: Dp = 20.dp,
    val radius30: Dp = 30.dp,
    val radiusFull: Dp = 100.dp,
)

/** Default do sistema; a marca pode sobrescrever se quiser. */
val defaultRadius = Radius()

val LocalRadius =
    staticCompositionLocalOf<Radius> {
        error("Nenhum Radius provido. Envolva a UI em AppTheme { }.")
    }
