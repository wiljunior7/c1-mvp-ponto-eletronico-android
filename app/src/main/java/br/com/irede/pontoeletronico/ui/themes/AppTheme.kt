package br.com.irede.pontoeletronico.ui.themes

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import br.com.irede.pontoeletronico.ui.themes.brand.BrandAssets
import br.com.irede.pontoeletronico.ui.themes.brand.LocalBrandAssets
import br.com.irede.pontoeletronico.ui.themes.brand.brandAssets
import br.com.irede.pontoeletronico.ui.themes.brand.brandColors
import br.com.irede.pontoeletronico.ui.themes.brand.brandType
import br.com.irede.pontoeletronico.ui.themes.tokens.LocalRadius
import br.com.irede.pontoeletronico.ui.themes.tokens.LocalSemanticColors
import br.com.irede.pontoeletronico.ui.themes.tokens.LocalShapes
import br.com.irede.pontoeletronico.ui.themes.tokens.LocalSpacing
import br.com.irede.pontoeletronico.ui.themes.tokens.LocalTypography
import br.com.irede.pontoeletronico.ui.themes.tokens.Radius
import br.com.irede.pontoeletronico.ui.themes.tokens.SemanticColors
import br.com.irede.pontoeletronico.ui.themes.tokens.Shapes
import br.com.irede.pontoeletronico.ui.themes.tokens.Spacing
import br.com.irede.pontoeletronico.ui.themes.tokens.Typography
import br.com.irede.pontoeletronico.ui.themes.tokens.defaultRadius
import br.com.irede.pontoeletronico.ui.themes.tokens.defaultShapes
import br.com.irede.pontoeletronico.ui.themes.tokens.defaultSpacing

/**
 * Ponto UNICO de leitura do tema. Componentes usam AppTheme.colors,
 * AppTheme.typography, AppTheme.shapes, AppTheme.spacing, AppTheme.assets -- nunca
 * importam de brand/ nem usam valor literal.
 */
object AppTheme {
    val colors: SemanticColors
        @Composable
        @ReadOnlyComposable
        get() = LocalSemanticColors.current

    val typography: Typography
        @Composable
        @ReadOnlyComposable
        get() = LocalTypography.current

    val shapes: Shapes
        @Composable
        @ReadOnlyComposable
        get() = LocalShapes.current

    val spacing: Spacing
        @Composable
        @ReadOnlyComposable
        get() = LocalSpacing.current

    val radius: Radius
        @Composable
        @ReadOnlyComposable
        get() = LocalRadius.current

    val assets: BrandAssets
        @Composable
        @ReadOnlyComposable
        get() = LocalBrandAssets.current
}

@Composable
fun AppTheme(
    colors: SemanticColors = brandColors,
    typography: Typography = brandType,
    shapes: Shapes = defaultShapes,
    spacing: Spacing = defaultSpacing,
    radius: Radius = defaultRadius,
    assets: BrandAssets = brandAssets,
    content: @Composable () -> Unit,
) {
    val colorScheme =
        lightColorScheme(
            primary = colors.primary,
            onPrimary = colors.onPrimary,
            secondary = colors.secondary,
            background = colors.background,
            onBackground = colors.onBackground,
            surface = colors.surface,
            onSurface = colors.onSurface,
            error = colors.error,
            onError = colors.onError,
        )
    CompositionLocalProvider(
        LocalSemanticColors provides colors,
        LocalTypography provides typography,
        LocalShapes provides shapes,
        LocalSpacing provides spacing,
        LocalRadius provides radius,
        LocalBrandAssets provides assets,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            content = content,
        )
    }
}
