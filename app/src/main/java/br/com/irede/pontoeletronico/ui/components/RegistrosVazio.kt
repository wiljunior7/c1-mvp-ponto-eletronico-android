package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EventBusy
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Estado vazio da lista de registros do dia: caso específico de [EstadoVazio]
 * com o ícone e os textos próprios da tela Dia.
 */
@Composable
fun RegistrosVazio(
    modifier: Modifier = Modifier,
    titulo: String = "Nenhum registro neste dia",
    descricao: String = "Os pontos que você registrar aparecem aqui.",
) {
    EstadoVazio(
        titulo = titulo,
        descricao = descricao,
        icone = Icons.Filled.EventBusy,
        modifier = modifier,
    )
}

@Preview(showBackground = true)
@Composable
private fun RegistrosVazioPreview() {
    AppTheme {
        RegistrosVazio(modifier = Modifier.padding(AppTheme.spacing.md))
    }
}
