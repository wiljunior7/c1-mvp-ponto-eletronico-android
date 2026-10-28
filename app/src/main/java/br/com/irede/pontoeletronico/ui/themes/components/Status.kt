package br.com.irede.pontoeletronico.ui.themes.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Enum com os tipos de status do registro de ponto e suas mensagens padrão.
 */
enum class TipoStatus(
    val rotulo: String,
) {
    JORNADA_COMPLETA("Jornada Completa"),
    EM_TRABALHO("Em trabalho"),
    SEM_REGISTRO("Sem registro"),
}

/**
 * Retorna o par de cores (Background, Content/Text) de acordo com o tipo de status lido do AppTheme.
 */
@Composable
fun TipoStatus.obterCores(): Pair<Color, Color> =
    when (this) {
        TipoStatus.JORNADA_COMPLETA -> AppTheme.colors.successContainer to AppTheme.colors.success
        TipoStatus.EM_TRABALHO -> AppTheme.colors.warningContainer to AppTheme.colors.warning
        TipoStatus.SEM_REGISTRO -> AppTheme.colors.errorContainer to AppTheme.colors.error
    }

/**
 * Componente de Tag/Pílula de Status reutilizável.
 * Exibe um pill com fundo em tom claro e texto destacado, lendo exclusivamente de AppTheme.colors.
 */
@Composable
fun StatusTag(
    tipo: TipoStatus,
    modifier: Modifier = Modifier,
) {
    val (containerColor, contentColor) = tipo.obterCores()

    Box(
        modifier =
            modifier
                .clip(CircleShape)
                .background(containerColor)
                .padding(
                    horizontal = AppTheme.spacing.spacing16,
                    vertical = AppTheme.spacing.spacing8,
                ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = tipo.rotulo,
            style = AppTheme.typography.legenda,
            color = contentColor,
            maxLines = 1,
            softWrap = false,
        )
    }
}

/**
 * Sobrecarga do componente StatusTag aceitando um texto customizado.
 */
@Composable
fun StatusTag(
    texto: String,
    tipo: TipoStatus,
    modifier: Modifier = Modifier,
) {
    val (containerColor, contentColor) = tipo.obterCores()

    Box(
        modifier =
            modifier
                .clip(CircleShape)
                .background(containerColor)
                .padding(
                    horizontal = AppTheme.spacing.spacing16,
                    vertical = AppTheme.spacing.spacing8,
                ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = texto,
            style = AppTheme.typography.legenda,
            color = contentColor,
            maxLines = 1,
            softWrap = false,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun StatusTagPreview() {
    AppTheme {
        Column(
            modifier = Modifier.padding(AppTheme.spacing.spacing16),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.spacing12),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.spacing8),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                StatusTag(tipo = TipoStatus.JORNADA_COMPLETA)
                StatusTag(tipo = TipoStatus.EM_TRABALHO)
                StatusTag(tipo = TipoStatus.SEM_REGISTRO)
            }
        }
    }
}
