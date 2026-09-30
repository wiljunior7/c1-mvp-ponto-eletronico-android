package br.com.irede.pontoeletronico.ui.themes.brand

import androidx.compose.ui.graphics.Color
import br.com.irede.pontoeletronico.ui.themes.tokens.SemanticColors

/**
 * Paleta CONCRETA da marca: preenche o contrato SemanticColors.
 * Cada empresa parceira troca estes valores.
 */
val brandColors =
    SemanticColors(
        primary = Color(0xFF2E5AAC),
        onPrimary = Color(0xFFFFFFFF),
        background = Color(0xFFFDFDFD),
        onBackground = Color(0xFF1A1C1E),
        surface = Color(0xFFFFFFFF),
        onSurface = Color(0xFF1A1C1E),
        error = Color(0xFFBA1A1A),
        onError = Color(0xFFFFFFFF),
    )
