package br.com.irede.pontoeletronico.ui.themes.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Tipo de registro de ponto eletrônico (Entrada/Saída).
 */
enum class TipoRegistro(
    val titulo: String,
    val isEntrada: Boolean,
) {
    ENTRADA("Entrada", true),
    SAIDA("Saída", false),
}

/**
 * Indicador circular com seta diagonal baseado no design do Card.svg.
 */
@Composable
private fun IndicadorRegistro(
    tipo: TipoRegistro,
    modifier: Modifier = Modifier,
) {
    val circleColor = AppTheme.colors.primary
    val arrowColor =
        if (tipo.isEntrada) {
            AppTheme.colors.success
        } else {
            AppTheme.colors.error
        }

    Canvas(modifier = modifier) {
        val strokeWidth = 4.dp.toPx()
        val width = size.width
        val height = size.height

        // Borda circular do indicador
        drawCircle(
            color = circleColor,
            radius = (size.minDimension / 2) - (strokeWidth / 2),
            style = Stroke(width = strokeWidth),
        )

        val path = Path()
        if (tipo.isEntrada) {
            // Seta apontando para cima e para a direita (Entrada)
            path.moveTo(width * 0.35f, height * 0.65f)
            path.lineTo(width * 0.65f, height * 0.35f)
            path.moveTo(width * 0.45f, height * 0.35f)
            path.lineTo(width * 0.65f, height * 0.35f)
            path.lineTo(width * 0.65f, height * 0.55f)
        } else {
            // Seta apontando para baixo e para a direita (Saída)
            path.moveTo(width * 0.35f, height * 0.35f)
            path.lineTo(width * 0.65f, height * 0.65f)
            path.moveTo(width * 0.45f, height * 0.65f)
            path.lineTo(width * 0.65f, height * 0.65f)
            path.lineTo(width * 0.65f, height * 0.45f)
        }

        drawPath(
            path = path,
            color = arrowColor,
            style =
                Stroke(
                    width = strokeWidth + 0.5.dp.toPx(),
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round,
                ),
        )
    }
}

/**
 * Componente reutilizável para exibição de um item de registro de ponto.
 * Apresenta o tipo (Entrada/Saída) e o horário posicionado logo abaixo com a tipografia de hora do tema.
 */
@Composable
fun ItemRegistro(
    tipo: TipoRegistro,
    horario: String,
    modifier: Modifier = Modifier,
    data: String? = null,
    observacao: String? = null,
    status: String? = null,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = AppTheme.shapes.medium,
        colors =
            CardDefaults.cardColors(
                containerColor = AppTheme.colors.surface,
                contentColor = AppTheme.colors.onSurface,
            ),
        border = BorderStroke(2.dp, AppTheme.colors.onSurface.copy(alpha = 0.12f)),


    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(AppTheme.spacing.lg),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // Indicador de tipo de registro com círculo e seta
            IndicadorRegistro(
                tipo = tipo,
                modifier = Modifier.size(52.dp),
            )

            Spacer(modifier = Modifier.width(AppTheme.spacing.md))

            // Coluna com o tipo (Entrada/Saída) e o horário com AppTheme.typography.hora
            Column(
                modifier = Modifier.weight(1f),
            ) {
                Text(
                    text = tipo.titulo,
                    style = AppTheme.typography.legenda,
                    color = AppTheme.colors.primary,
                )

                Text(
                    text = horario,
                    style = AppTheme.typography.hora,
                    color = AppTheme.colors.onSurface,
                )

                if (!data.isNullOrBlank()) {
                    Text(
                        text = data,
                        style = AppTheme.typography.legenda,
                        color = AppTheme.colors.onSurface.copy(alpha = 0.7f),
                    )
                }

                if (!observacao.isNullOrBlank()) {
                    Text(
                        text = observacao,
                        style = AppTheme.typography.legenda,
                        color = AppTheme.colors.onSurface.copy(alpha = 0.6f),
                    )
                }
            }

            if (!status.isNullOrBlank()) {
                Spacer(modifier = Modifier.width(AppTheme.spacing.sm))
                Text(
                    text = status,
                    style = AppTheme.typography.legenda,
                    color = AppTheme.colors.primary,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ItemRegistroPreview() {
    AppTheme {
        Column(
            modifier = Modifier.padding(AppTheme.spacing.md),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm),
        ) {
            ItemRegistro(
                tipo = TipoRegistro.ENTRADA,
                horario = "08:30",
            )

            ItemRegistro(
                tipo = TipoRegistro.SAIDA,
                horario = "18:00",
            )
        }
    }
}
