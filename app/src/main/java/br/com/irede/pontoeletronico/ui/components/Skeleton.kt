package br.com.irede.pontoeletronico.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Brush animado (shimmer) usado nos blocos de skeleton. Desliza um brilho
 * horizontal sobre um tom esmaecido derivado de onSurface.
 */
@Composable
private fun shimmerBrush(): Brush {
    val transicao = rememberInfiniteTransition(label = "skeleton")
    val deslocamento by transicao.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec =
            infiniteRepeatable(
                animation = tween(durationMillis = 1200, easing = LinearEasing),
                repeatMode = RepeatMode.Restart,
            ),
        label = "deslocamento",
    )
    val base = AppTheme.colors.onSurface.copy(alpha = 0.08f)
    val brilho = AppTheme.colors.onSurface.copy(alpha = 0.18f)
    return Brush.linearGradient(
        colors = listOf(base, brilho, base),
        start = Offset(deslocamento - 400f, 0f),
        end = Offset(deslocamento, 0f),
    )
}

/**
 * Bloco esmaecido e animado para montar estados de carregamento: use com o
 * tamanho/forma do conteudo que vai aparecer no lugar.
 */
@Composable
fun SkeletonBox(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(AppTheme.radius.radius12),
) {
    Box(modifier = modifier.clip(shape).background(shimmerBrush()))
}

/**
 * Esqueleto no formato do ItemRegistro (circulo + duas linhas), exibido
 * enquanto a lista de registros do dia carrega.
 */
@Composable
fun RegistroSkeleton(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = AppTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = AppTheme.colors.surface),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(AppTheme.spacing.spacing16),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SkeletonBox(modifier = Modifier.size(52.dp), shape = CircleShape)
            Spacer(modifier = Modifier.width(AppTheme.spacing.spacing16))
            Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.spacing8)) {
                SkeletonBox(modifier = Modifier.width(80.dp).height(12.dp))
                SkeletonBox(modifier = Modifier.width(140.dp).height(20.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RegistroSkeletonPreview() {
    AppTheme {
        Column(
            modifier = Modifier.padding(AppTheme.spacing.spacing16),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.spacing12),
        ) {
            RegistroSkeleton()
            RegistroSkeleton()
            RegistroSkeleton()
        }
    }
}
