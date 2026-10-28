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

val brandAssets =
    BrandAssets(
        // TODO(brand): placeholder. Trocar por R.drawable.<logo_real> quando o
        //  logo oficial da marca for adicionado em res/drawable.
        logo = R.mipmap.ic_launcher,
        iconeHistorico = R.drawable.ic_clock_4421068,
    )

val LocalBrandAssets =
    staticCompositionLocalOf<BrandAssets> {
        error("Nenhum BrandAssets provido. Envolva a UI em AppTheme { }.")
    }
