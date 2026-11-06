package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.components.AppDialogErro

/**
 * Feedback de falha no registro, apresentado como diálogo (modal) sobre a tela
 * Dia via [AppDialogErro]. A ação de confirmação dispara [onConcluir].
 */
@Composable
fun RegistroFalhouScreen(
    onConcluir: () -> Unit,
    modifier: Modifier = Modifier,
) {
    AppDialogErro(
        onConfirmar = onConcluir,
        descricao = "Entre em contato com a empresa para mais detalhes.",
        modifier = modifier,
    )
}
