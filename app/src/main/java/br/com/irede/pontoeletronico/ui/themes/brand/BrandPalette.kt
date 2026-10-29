package br.com.irede.pontoeletronico.ui.themes.brand

import androidx.compose.ui.graphics.Color

/**
 * Paleta PRIMITIVA da marca: valores crus de cor, espelhando as variaveis
 * de cor do Figma. Nao deve ser lida diretamente pelos componentes; serve
 * de base para preencher os papeis semanticos em brandColors.
 */
object BrandPalette {
    // Neutros
    val neutral0 = Color(0xFFFFFFFF)
    val neutral25 = Color(0xFFFCFCFC)
    val neutral50 = Color(0xFFF8F8F8)
    val neutral100 = Color(0xFFF3F3F3)
    val neutral200 = Color(0xFFE5E4E4)
    val neutral300 = Color(0xFFDADADA)
    val neutral500 = Color(0xFFBEBEBE)
    val neutral600 = Color(0xFF525252)
    val neutral800 = Color(0xFF2E2E2E)
    val neutral900 = Color(0xFF000000)

    // Roxo (marca)
    val purple300 = Color(0xFFA49EE7)
    val purple400 = Color(0xFF9D7FFF)
    val purple600 = Color(0xFF4C40D8)

    // Feedback
    val green500 = Color(0xFF25B82B)
    val red500 = Color(0xFFFA1228)
    val olive100 = Color(0xFFD3DEC4)
}
