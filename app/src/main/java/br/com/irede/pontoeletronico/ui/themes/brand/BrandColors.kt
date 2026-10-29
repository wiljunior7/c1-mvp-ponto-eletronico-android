package br.com.irede.pontoeletronico.ui.themes.brand

import br.com.irede.pontoeletronico.ui.themes.tokens.SemanticColors

/**
 * Paleta CONCRETA da marca: preenche o contrato SemanticColors a partir dos
 * valores primitivos (BrandPalette), espelhando os papeis de cor do Figma.
 * Cada empresa parceira troca estes valores.
 */
val brandColors =
    SemanticColors(
        primary = BrandPalette.purple600,
        onPrimary = BrandPalette.neutral0,
        background = BrandPalette.neutral25,
        onBackground = BrandPalette.neutral800,
        surface = BrandPalette.neutral0,
        onSurface = BrandPalette.neutral800,
        error = BrandPalette.red500,
        onError = BrandPalette.neutral0,
        secondary = BrandPalette.purple300,
        surfaceVariant = BrandPalette.neutral50,
        onSurfaceVariant = BrandPalette.neutral600,
        outline = BrandPalette.neutral500,
        outlineBrand = BrandPalette.purple600,
        success = BrandPalette.green500,
    )
