package br.com.irede.pontoeletronico.ui.themes.tokens

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/** CONTRATO de shapes: cantos por tamanho. */
@Immutable
data class Shapes(
    val small: Shape,
    val medium: Shape,
    val large: Shape,
)

/** Default do sistema; a marca pode sobrescrever se quiser. */
val defaultShapes =
    Shapes(
        small = RoundedCornerShape(4.dp),
        medium = RoundedCornerShape(8.dp),
        large = RoundedCornerShape(16.dp),
    )

val LocalShapes =
    staticCompositionLocalOf<Shapes> {
        error("Nenhum Shapes provido. Envolva a UI em AppTheme { }.")
    }
