package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Célula de um dia no calendário da semana: a sigla do dia (Dom, Seg...) acima
 * e o número do dia abaixo. Quando [selecionado], ganha fundo e texto na cor
 * da marca; caso contrário usa a surfaceVariant neutra.
 *
 * Componente controlado: quem usa decide o estado e reage ao toque via [onClick].
 */
@Composable
fun CalendarioDiaItem(
    diaSemana: String,
    diaMes: String,
    selecionado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val corFundo =
        if (selecionado) {
            AppTheme.colors.secondary.copy(alpha = 0.25f)
        } else {
            AppTheme.colors.surfaceVariant
        }
    val corSigla =
        if (selecionado) AppTheme.colors.primary else AppTheme.colors.onSurfaceVariant
    val corNumero =
        if (selecionado) AppTheme.colors.primary else AppTheme.colors.onSurface

    Surface(
        modifier =
            modifier
                .width(40.dp)
                .selectable(selected = selecionado, onClick = onClick),
        shape = AppTheme.shapes.medium,
        color = corFundo,
    ) {
        Column(
            modifier = Modifier.padding(vertical = AppTheme.spacing.sm),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs),
        ) {
            Text(
                text = diaSemana,
                style = AppTheme.typography.legenda,
                color = corSigla,
                textAlign = TextAlign.Center,
            )
            Text(
                text = diaMes,
                style = AppTheme.typography.titulo3,
                color = corNumero,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CalendarioDiaItemPreview() {
    AppTheme {
        Row(
            modifier = Modifier.padding(AppTheme.spacing.md),
            horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm),
        ) {
            CalendarioDiaItem(diaSemana = "Seg", diaMes = "01", selecionado = false, onClick = {})
            CalendarioDiaItem(diaSemana = "Ter", diaMes = "02", selecionado = true, onClick = {})
            CalendarioDiaItem(diaSemana = "Qua", diaMes = "03", selecionado = false, onClick = {})
        }
    }
}
