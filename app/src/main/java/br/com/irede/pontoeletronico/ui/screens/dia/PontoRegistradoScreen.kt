package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.components.AppDialogSucesso

/**
 * Feedback de ponto registrado, apresentado como diálogo (modal) sobre a tela
 * Dia via [AppDialogSucesso]. O fechamento (toque fora) dispara [onConcluir].
 */
@Composable
fun PontoRegistradoScreen(
    onConcluir: () -> Unit,
    modifier: Modifier = Modifier,
) {
    AppDialogSucesso(
        onConcluir = onConcluir,
        modifier = modifier,
        descricao = "Sua batida foi registrada com sucesso.",
    )
}
