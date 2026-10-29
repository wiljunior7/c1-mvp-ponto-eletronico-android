package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.components.SecundaryButton
import br.com.irede.pontoeletronico.ui.components.TextButtonComponent
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun RegistroPontoScreen(
    onPontoRegistrado: () -> Unit,
    onRegistroFalhou: () -> Unit,
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PlaceholderScreen(titulo = "Registro de Ponto", modifier = modifier) {
        PrimaryButton(action = onPontoRegistrado, text = "Registrar", enable = true)
        SecundaryButton(action = onRegistroFalhou, text = "Simular falha", enable = true)
        TextButtonComponent(action = onVoltar, text = "Voltar", enable = true)
    }
}
