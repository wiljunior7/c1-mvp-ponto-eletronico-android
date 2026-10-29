package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun RegistroFalhouScreen(
    onConcluir: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PlaceholderScreen(titulo = "Registro falhou", modifier = modifier) {
        PrimaryButton(action = onConcluir, text = "Concluir", enable = true)
    }
}
