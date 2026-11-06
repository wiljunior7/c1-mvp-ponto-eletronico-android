package br.com.irede.pontoeletronico.ui.screens.historico

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.components.AppDialogSucesso

/**
 * Feedback de contestação em análise (#32), apresentado como diálogo sobre o
 * Detalhe do Registro via [AppDialogSucesso]. OK ou toque fora disparam [onConcluir].
 */
@Composable
fun ContestacaoAnaliseScreen(
    onConcluir: () -> Unit,
    modifier: Modifier = Modifier,
) {
    AppDialogSucesso(
        onConcluir = onConcluir,
        modifier = modifier,
        titulo = "Contestação em Análise",
        descricao = "Entre em contato com a empresa para mais detalhes",
        textoAcao = "OK",
    )
}
