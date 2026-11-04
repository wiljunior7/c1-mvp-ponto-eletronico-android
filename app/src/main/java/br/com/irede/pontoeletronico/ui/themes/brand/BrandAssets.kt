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
    @param:DrawableRes val iconeHistorico: Int,
)

val brandAssets: BrandAssets
    get() =
        BrandAssets(
            logo = R.drawable.ic_logo,
            iconeHistorico = R.drawable.ic_clock_4421068,
        )

val LocalBrandAssets =
    staticCompositionLocalOf<BrandAssets> {
        error("Nenhum BrandAssets provido. Envolva a UI em AppTheme { }.")
    }
