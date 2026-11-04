package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.irede.pontoeletronico.ui.themes.AppTheme

// Estados reutilizáveis de conteúdo para qualquer tela (ver #22): EstadoVazio
// (lista sem itens) e EstadoErro (falha com ação opcional de "tentar de novo").
// O estado de carregamento é coberto pelo SkeletonBox/RegistroSkeleton.
// Ambos leem apenas de AppTheme e compartilham o layout base MensagemEstado.

/** Layout base: ícone, título, descrição e uma ação opcional, centralizados. */
@Composable
private fun MensagemEstado(
    icone: ImageVector,
    corIcone: Color,
    titulo: String,
    descricao: String,
    modifier: Modifier = Modifier,
    acao: (@Composable () -> Unit)? = null,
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
            imageVector = icone,
            contentDescription = null,
            tint = corIcone,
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
        acao?.invoke()
    }
}

/**
 * Estado vazio reutilizável: ícone, título e texto de apoio. [icone] permite
 * adaptar a ilustração por tela (padrão: caixa de entrada vazia).
 */
@Composable
fun EstadoVazio(
    titulo: String,
    descricao: String,
    modifier: Modifier = Modifier,
    icone: ImageVector = Icons.Filled.Inbox,
) {
    MensagemEstado(
        icone = icone,
        corIcone = AppTheme.colors.onSurfaceVariant,
        titulo = titulo,
        descricao = descricao,
        modifier = modifier,
    )
}

/**
 * Estado de erro reutilizável: ícone de falha, título, mensagem e uma ação
 * opcional "tentar de novo" ([onTentarNovamente]).
 */
@Composable
fun EstadoErro(
    mensagem: String,
    modifier: Modifier = Modifier,
    titulo: String = "Algo deu errado",
    textoAcao: String = "Tentar de novo",
    onTentarNovamente: (() -> Unit)? = null,
) {
    MensagemEstado(
        icone = Icons.Filled.ErrorOutline,
        corIcone = AppTheme.colors.error,
        titulo = titulo,
        descricao = mensagem,
        modifier = modifier,
        acao = onTentarNovamente?.let { tentar -> { SecundaryButton(action = tentar, text = textoAcao, enable = true) } },
    )
}

@Preview(showBackground = true, name = "Estado vazio")
@Composable
private fun EstadoVazioPreview() {
    AppTheme {
        EstadoVazio(
            titulo = "Nada por aqui",
            descricao = "Os itens que você adicionar aparecem aqui.",
            modifier = Modifier.padding(AppTheme.spacing.md),
        )
    }
}

@Preview(showBackground = true, name = "Estado de erro")
@Composable
private fun EstadoErroPreview() {
    AppTheme {
        EstadoErro(
            mensagem = "Não foi possível carregar os dados. Verifique sua conexão.",
            onTentarNovamente = {},
            modifier = Modifier.padding(AppTheme.spacing.md),
        )
    }
}
