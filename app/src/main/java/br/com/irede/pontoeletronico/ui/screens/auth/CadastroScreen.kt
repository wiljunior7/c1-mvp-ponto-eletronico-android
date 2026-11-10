package br.com.irede.pontoeletronico.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.irede.pontoeletronico.domain.auth.CampoCadastro
import br.com.irede.pontoeletronico.ui.components.AppBotaoVoltar
import br.com.irede.pontoeletronico.ui.components.AppCampo
import br.com.irede.pontoeletronico.ui.components.AppPasswordField
import br.com.irede.pontoeletronico.ui.components.AppTextField
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.components.TextButtonComponent
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Tela Criar conta no layout do Figma, com os campos que a API pede
 * (`POST /usuarios { cpf, funcao, nome, senha }`): nome, CPF, funcao, senha e
 * confirmacao, com os erros abaixo de cada campo (ex.: "As senhas nao coincidem.").
 */
@Composable
fun CadastroScreen(
    onContaCriada: () -> Unit,
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CadastroViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    CadastroConteudo(
        nome = viewModel.nome,
        cpf = viewModel.cpf,
        funcao = viewModel.funcao,
        senha = viewModel.senha,
        confirmarSenha = viewModel.confirmarSenha,
        erros = uiState.erros,
        onCriarConta = { viewModel.criarConta(aoCriar = onContaCriada) },
        onVoltar = onVoltar,
        modifier = modifier,
    )
}

/** Desenho da tela, sem ViewModel (preview e testes). */
@Composable
private fun CadastroConteudo(
    nome: TextFieldState,
    cpf: TextFieldState,
    funcao: TextFieldState,
    senha: TextFieldState,
    confirmarSenha: TextFieldState,
    erros: Map<CampoCadastro, String>,
    onCriarConta: () -> Unit,
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(AppTheme.colors.background)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(AppTheme.spacing.lg),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
    ) {
        AppBotaoVoltar(onClick = onVoltar)
        Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs)) {
            Text(text = "Criar conta", style = AppTheme.typography.titulo1, color = AppTheme.colors.onBackground)
            Text(
                text = "Preencha seus dados para acessar o aplicativo.",
                style = AppTheme.typography.texto,
                color = AppTheme.colors.onSurfaceVariant,
            )
        }
        AppCampo(rotulo = "Nome completo", erro = erros[CampoCadastro.NOME]) {
            AppTextField(state = nome, placeholder = "Seu nome completo", error = CampoCadastro.NOME in erros)
        }
        AppCampo(rotulo = "CPF", erro = erros[CampoCadastro.CPF]) {
            AppTextField(
                state = cpf,
                placeholder = "Somente os 11 números",
                error = CampoCadastro.CPF in erros,
                keyboardType = KeyboardType.Number,
            )
        }
        AppCampo(rotulo = "Função", erro = erros[CampoCadastro.FUNCAO]) {
            AppTextField(state = funcao, placeholder = "Ex.: Analista de RH", error = CampoCadastro.FUNCAO in erros)
        }
        AppCampo(rotulo = "Senha", erro = erros[CampoCadastro.SENHA]) {
            AppPasswordField(state = senha, placeholder = "Mínimo de 8 caracteres", error = CampoCadastro.SENHA in erros)
        }
        AppCampo(rotulo = "Confirmar senha", erro = erros[CampoCadastro.CONFIRMAR_SENHA]) {
            AppPasswordField(
                state = confirmarSenha,
                placeholder = "Digite a senha novamente",
                error = CampoCadastro.CONFIRMAR_SENHA in erros,
            )
        }
        Spacer(modifier = Modifier.height(AppTheme.spacing.xl))
        PrimaryButton(action = onCriarConta, text = "CRIAR CONTA", enable = true)
        Row(modifier = Modifier.align(Alignment.CenterHorizontally), verticalAlignment = Alignment.CenterVertically) {
            Text(text = "Já tem uma conta?", style = AppTheme.typography.legenda, color = AppTheme.colors.onBackground)
            TextButtonComponent(action = onVoltar, text = "Entrar", enable = true)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CadastroScreenPreview() {
    AppTheme {
        CadastroConteudo(
            nome = TextFieldState(),
            cpf = TextFieldState(),
            funcao = TextFieldState(),
            senha = TextFieldState(),
            confirmarSenha = TextFieldState(),
            erros = emptyMap(),
            onCriarConta = {},
            onVoltar = {},
        )
    }
}

@Preview(showBackground = true, name = "Criar conta - senhas diferentes")
@Composable
private fun CadastroScreenErroPreview() {
    AppTheme {
        CadastroConteudo(
            nome = TextFieldState("Mariana Souza Oliveira"),
            cpf = TextFieldState("12345678909"),
            funcao = TextFieldState("Analista de RH"),
            senha = TextFieldState("12345678"),
            confirmarSenha = TextFieldState("1234567"),
            erros = mapOf(CampoCadastro.CONFIRMAR_SENHA to "As senhas não coincidem."),
            onCriarConta = {},
            onVoltar = {},
        )
    }
}
