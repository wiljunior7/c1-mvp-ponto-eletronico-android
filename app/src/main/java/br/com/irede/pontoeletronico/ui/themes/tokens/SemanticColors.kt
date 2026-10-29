package br.com.irede.pontoeletronico.ui.themes.tokens

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * CONTRATO de cor (o "encaixe"): apenas papeis semanticos, sem valor
 * concreto. NAO se mexe aqui. A paleta real vive em brand/brandColors.
 * Componentes leem via AppTheme.colors, nunca uma Color literal.
 */
@Immutable
data class SemanticColors(
    val primary: Color,
    val onPrimary: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val error: Color,
    val onError: Color,
    // Papeis adicionados na sincronizacao com o Figma.
    val secondary: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    val outline: Color,
    val outlineBrand: Color,
    val success: Color,
)

val LocalSemanticColors =
    staticCompositionLocalOf<SemanticColors> {
        error("Nenhum SemanticColors provido. Envolva a UI em AppTheme { }.")
    }
