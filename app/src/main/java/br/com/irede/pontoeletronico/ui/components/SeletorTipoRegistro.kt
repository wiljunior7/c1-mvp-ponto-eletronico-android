package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Alternador Entrada/Saída do modal de registro. O tipo selecionado ganha
 * destaque na cor semântica (Entrada = success, Saída = error) com borda e
 * texto; o não selecionado fica neutro na surfaceVariant.
 *
 * Controlado: recebe o tipo selecionado e delega a troca via [onSelecionar].
 */
@Composable
fun SeletorTipoRegistro(
    tipoSelecionado: TipoRegistro,
    onSelecionar: (TipoRegistro) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm),
    ) {
        TipoRegistro.entries.forEach { tipo ->
            val selecionado = tipo == tipoSelecionado
            val corDestaque =
                if (tipo.isEntrada) AppTheme.colors.success else AppTheme.colors.error

            Surface(
                onClick = { onSelecionar(tipo) },
                enabled = enabled,
                modifier = Modifier.weight(1f),
                shape = AppTheme.shapes.medium,
                color = if (selecionado) AppTheme.colors.surface else AppTheme.colors.surfaceVariant,
                contentColor = if (selecionado) corDestaque else AppTheme.colors.onSurfaceVariant,
                border = if (selecionado) BorderStroke(1.dp, corDestaque) else null,
            ) {
                Text(
                    text = tipo.titulo.uppercase(),
                    style = AppTheme.typography.texto,
                    textAlign = TextAlign.Center,
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(vertical = AppTheme.spacing.md),
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SeletorTipoRegistroPreview() {
    AppTheme {
        var tipo by remember { mutableStateOf(TipoRegistro.ENTRADA) }
        Column(
            modifier = Modifier.padding(AppTheme.spacing.md),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
        ) {
            SeletorTipoRegistro(tipoSelecionado = tipo, onSelecionar = { tipo = it })
            SeletorTipoRegistro(tipoSelecionado = TipoRegistro.SAIDA, onSelecionar = {})
        }
    }
}
