package br.com.irede.pontoeletronico.ui.screens.perfil

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.irede.pontoeletronico.domain.model.Usuario
import br.com.irede.pontoeletronico.ui.components.AppCampo
import br.com.irede.pontoeletronico.ui.components.AppTextField
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Tela Meu perfil (#35), fiel ao Figma: foto, nome completo e e-mail (so
 * leitura, vindos da sessao) e SAIR DA CONTA, que encerra a sessao.
 */
@Composable
fun PerfilScreen(
    modifier: Modifier = Modifier,
    onSairDaConta: () -> Unit = {},
    viewModel: PerfilViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    PerfilConteudo(
        usuario = uiState.usuario,
        podeSair = !uiState.carregando,
        onSair = { viewModel.sair(aoSair = onSairDaConta) },
        modifier = modifier,
    )
}

/** Desenho da tela, sem ViewModel (preview e testes). */
@Composable
private fun PerfilConteudo(
    usuario: Usuario?,
    podeSair: Boolean,
    onSair: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .padding(AppTheme.spacing.lg),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
    ) {
        Text(text = "Meu perfil", style = AppTheme.typography.titulo1, color = AppTheme.colors.onBackground)
        FotoPerfil(modifier = Modifier.align(Alignment.CenterHorizontally))
        CampoSomenteLeitura(rotulo = "Nome completo", valor = usuario?.nome.orEmpty())
        CampoSomenteLeitura(rotulo = "E-mail", valor = usuario?.email.orEmpty())
        Spacer(Modifier.weight(1f))
        PrimaryButton(action = onSair, text = "SAIR DA CONTA", enable = podeSair)
    }
}

@Composable
private fun CampoSomenteLeitura(
    rotulo: String,
    valor: String,
) {
    // Recria o estado quando o valor chega da sessao (carregamento assincrono).
    val estado = remember(valor) { TextFieldState(valor) }
    AppCampo(rotulo = rotulo) {
        AppTextField(state = estado, placeholder = "", readOnly = true)
    }
}

/** shortcut: avatar generico ate o back end fornecer a foto do funcionario. */
@Composable
private fun FotoPerfil(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(FRACAO_FOTO).aspectRatio(1f),
        shape = CircleShape,
        color = AppTheme.colors.surfaceVariant,
        contentColor = AppTheme.colors.primary,
    ) {
        Icon(
            imageVector = Icons.Filled.Person,
            contentDescription = "Foto de perfil",
            modifier = Modifier.padding(AppTheme.spacing.lg),
        )
    }
}

private const val FRACAO_FOTO = 0.3f

@Preview(showBackground = true)
@Composable
private fun PerfilScreenPreview() {
    AppTheme {
        PerfilConteudo(
            usuario = Usuario(nome = "Mariana Souza Oliveira", email = "mariana@empresa.com"),
            podeSair = true,
            onSair = {},
        )
    }
}
