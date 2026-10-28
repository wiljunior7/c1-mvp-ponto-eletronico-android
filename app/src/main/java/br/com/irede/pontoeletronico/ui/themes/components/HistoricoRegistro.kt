package br.com.irede.pontoeletronico.ui.themes.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.irede.pontoeletronico.R
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Componente de Card para exibição do Histórico de Registro de Ponto.
 * Exibe a data (ex: "Terça-Feira, 11/04/2026") e o horário com dígitos tabulares (ex: "08:05h")
 * acompanhados do ícone de relógio à direita.
 */
@Composable
fun HistoricoRegistro(
    data: String,
    horario: String,
    modifier: Modifier = Modifier,
    @DrawableRes iconRes: Int = R.drawable.ic_clock_4421068,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = AppTheme.shapes.medium,
        colors =
            CardDefaults.cardColors(
                containerColor = AppTheme.colors.surface,
                contentColor = AppTheme.colors.onSurface,
            ),
        border = BorderStroke(1.dp, AppTheme.colors.onSurface.copy(alpha = 0.12f)),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(AppTheme.spacing.spacing16),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.spacing4),
            ) {
                Text(
                    text = data,
                    style = AppTheme.typography.texto,
                    color = AppTheme.colors.onSurface,
                )
                Text(
                    text = horario,
                    style = AppTheme.typography.hora,
                    color = AppTheme.colors.onSurface,
                )
            }

            Image(
                painter = painterResource(id = iconRes),
                contentDescription = "Ícone de histórico de ponto",
                modifier = Modifier.size(52.dp),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HistoricoRegistroPreview() {
    AppTheme {
        Column(
            modifier = Modifier.padding(AppTheme.spacing.spacing16),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.spacing12),
        ) {
            HistoricoRegistro(
                data = "Terça-Feira, 11/04/2026",
                horario = "08:05h",
            )
        }
    }
}
