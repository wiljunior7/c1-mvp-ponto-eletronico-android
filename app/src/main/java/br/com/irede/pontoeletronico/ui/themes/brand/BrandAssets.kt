package br.com.irede.pontoeletronico.ui.themes.brand

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import br.com.irede.pontoeletronico.R

/**
 * Assets CONCRETOS da marca (logo, icones). Referencia recursos de
 * drawable/mipmap; cada empresa aponta para os seus.
 */
@Immutable
data class BrandAssets(
    @param:DrawableRes val logo: Int,
)

val brandAssets =
    BrandAssets(
        logo = R.mipmap.ic_launcher,
    )

val LocalBrandAssets =
    staticCompositionLocalOf<BrandAssets> {
        error("Nenhum BrandAssets provido. Envolva a UI em AppTheme { }.")
    }
