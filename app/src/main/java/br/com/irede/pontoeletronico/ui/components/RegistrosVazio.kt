package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EventBusy
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Estado vazio da lista de registros do dia: mostrado quando o dia
 * selecionado não tem nenhuma batida de ponto. Ícone discreto com título e
 * texto de apoio, centralizados.
 */
@Composable
fun RegistrosVazio(
    modifier: Modifier = Modifier,
    titulo: String = "Nenhum registro neste dia",
    descricao: String = "Os pontos que você registrar aparecem aqui.",
) {
    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(AppTheme.spacing.xl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm),
    ) {
        Icon(
            imageVector = Icons.Filled.EventBusy,
            contentDescription = null,
            tint = AppTheme.colors.onSurfaceVariant,
            modifier = Modifier.size(48.dp),
        )
        Text(
            text = titulo,
            style = AppTheme.typography.titulo3,
            color = AppTheme.colors.onBackground,
            textAlign = TextAlign.Center,
        )
        Text(
            text = descricao,
            style = AppTheme.typography.legenda,
            color = AppTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RegistrosVazioPreview() {
    AppTheme {
        RegistrosVazio(modifier = Modifier.padding(AppTheme.spacing.md))
    }
}
