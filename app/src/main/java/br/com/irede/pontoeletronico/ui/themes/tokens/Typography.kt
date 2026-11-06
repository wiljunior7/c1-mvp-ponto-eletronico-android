package br.com.irede.pontoeletronico.ui.themes.tokens

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle

/**
 * CONTRATO de tipografia: papeis semanticos de texto. As fontes
 * concretas vivem em brand/brandType.
 */
@Immutable
data class Typography(
    val titulo1: TextStyle,
    val titulo2: TextStyle,
    val titulo3: TextStyle,
    val texto: TextStyle,
    val legenda: TextStyle,
    val hora: TextStyle,
    /** Rotulo dos botoes de acao (Figma: Label/L Strong). */
    val botao: TextStyle,
)

val LocalTypography =
    staticCompositionLocalOf<Typography> {
        error("Nenhum Typography provido. Envolva a UI em AppTheme { }..")
    }
