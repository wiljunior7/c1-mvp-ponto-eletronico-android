package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Barra de topo do app (Material3 [TopAppBar]) com título e slots opcionais de
 * ação: um ícone de navegação "voltar" ([onVoltar]) à esquerda e um slot livre
 * à direita ([acao]), tipicamente o avatar do usuário ([AppTopBarAvatar]).
 *
 * Lê apenas de [AppTheme]. Vai no slot `topBar` de um `Scaffold`.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    titulo: String,
    modifier: Modifier = Modifier,
    onVoltar: (() -> Unit)? = null,
    acao: (@Composable () -> Unit)? = null,
) {
    TopAppBar(
        title = {
            Text(text = titulo, style = AppTheme.typography.titulo2)
        },
        modifier = modifier,
        navigationIcon = {
            if (onVoltar != null) {
                IconButton(onClick = onVoltar) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Voltar",
                    )
                }
            }
        },
        actions = { acao?.invoke() },
        colors =
            TopAppBarDefaults.topAppBarColors(
                containerColor = AppTheme.colors.primary,
                titleContentColor = AppTheme.colors.onPrimary,
                navigationIconContentColor = AppTheme.colors.onPrimary,
                actionIconContentColor = AppTheme.colors.onPrimary,
            ),
    )
}

/**
 * Avatar circular padrão para o slot de ação da [AppTopBar]. Placeholder com
 * ícone enquanto a foto real do funcionário não é carregada.
 */
@Composable
fun AppTopBarAvatar(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    IconButton(onClick = onClick, modifier = modifier) {
        Surface(
            modifier = Modifier.size(32.dp),
            shape = AppTheme.shapes.large,
            color = AppTheme.colors.onPrimary,
            contentColor = AppTheme.colors.primary,
        ) {
            Icon(
                imageVector = Icons.Filled.Person,
                contentDescription = "Perfil",
                modifier = Modifier.padding(AppTheme.spacing.xs),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, name = "TopBar - título + avatar")
@Composable
private fun AppTopBarAvatarPreview() {
    AppTheme {
        AppTopBar(
            titulo = "Histórico de Ponto",
            acao = { AppTopBarAvatar(onClick = {}) },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, name = "TopBar - voltar + título")
@Composable
private fun AppTopBarVoltarPreview() {
    AppTheme {
        AppTopBar(
            titulo = "Detalhes do Registro",
            onVoltar = {},
        )
    }
}

/**
 * Botao "voltar" das telas sem barra de topo (Criar conta, Conta criada): seta
 * em um circulo claro, como no Figma. Area de toque de 48dp (IconButton).
 */
@Composable
fun AppBotaoVoltar(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    IconButton(onClick = onClick, modifier = modifier) {
        Surface(shape = CircleShape, color = AppTheme.colors.surfaceVariant, contentColor = AppTheme.colors.primary) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Voltar",
                modifier = Modifier.padding(AppTheme.spacing.xs),
            )
        }
    }
}
