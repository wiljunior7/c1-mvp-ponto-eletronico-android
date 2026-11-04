package br.com.irede.pontoeletronico.ui.screens.historico

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun ContestacaoAnaliseScreen(
    onConcluir: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PlaceholderScreen(titulo = "Contestação em Análise", modifier = modifier) {
        PrimaryButton(action = onConcluir, text = "Concluir", enable = true)
    }
}
