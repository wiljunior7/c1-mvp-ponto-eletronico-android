package br.com.irede.pontoeletronico.ui.screens.historico

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.components.TextButtonComponent
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun HistoricoDetalheScreen(
    onContestar: () -> Unit,
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PlaceholderScreen(titulo = "Detalhes do Registro", modifier = modifier) {
        PrimaryButton(action = onContestar, text = "Contestar", enable = true)
        TextButtonComponent(action = onVoltar, text = "Voltar", enable = true)
    }
}
