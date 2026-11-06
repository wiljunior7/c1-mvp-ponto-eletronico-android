package br.com.irede.pontoeletronico.ui.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.irede.pontoeletronico.ui.components.AppCampo
import br.com.irede.pontoeletronico.ui.components.AppDialogErro
import br.com.irede.pontoeletronico.ui.components.AppPasswordField
import br.com.irede.pontoeletronico.ui.components.AppTextField
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.components.TextButtonComponent
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Tela de Login (#29), fiel ao Figma: fundo da marca com um cartao contendo o
 * logo, e-mail, senha (Mostrar/Ocultar), "Esqueci minha senha", ENTRAR e o link
 * para Criar conta. Credenciais invalidas abrem o dialogo de erro.
 */
@Composable
fun LoginScreen(
    onEntrar: () -> Unit,
    onCriarConta: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    LoginConteudo(
        email = viewModel.email,
        senha = viewModel.senha,
        emailInvalido = viewModel.emailInvalido,
        senhaVazia = viewModel.senhaVazia,
        onEntrar = { viewModel.entrar(aoEntrar = onEntrar) },
        onCriarConta = onCriarConta,
        modifier = modifier,
    )
    if (uiState.credenciaisInvalidas) {
        AppDialogErro(
            onConfirmar = viewModel::fecharErro,
            descricao = "Não existe usuário cadastrado com este e-mail e senha.",
            titulo = null,
        )
    }
}

/** Desenho da tela, sem ViewModel (preview e testes). */
@Composable
private fun LoginConteudo(
    email: TextFieldState,
    senha: TextFieldState,
    emailInvalido: Boolean,
    senhaVazia: Boolean,
    onEntrar: () -> Unit,
    onCriarConta: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier =
            modifier
                .fillMaxSize()
                .background(AppTheme.colors.primary)
                .imePadding()
                .padding(AppTheme.spacing.lg),
        contentAlignment = Alignment.Center,
    ) {
        // Rola dentro do cartao: com o teclado aberto o conteudo nao fica cortado.
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .background(AppTheme.colors.surface, AppTheme.shapes.large)
                    .verticalScroll(rememberScrollState())
                    .padding(AppTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Logo da marca (branco na Splash) tingido com a cor primaria sobre o cartao.
            Image(
                painter = painterResource(AppTheme.assets.logo),
                contentDescription = null,
                colorFilter = ColorFilter.tint(AppTheme.colors.primary),
                modifier = Modifier.fillMaxWidth(FRACAO_LOGO),
            )
            AppCampo(rotulo = "Email", erro = if (emailInvalido) "Informe um e-mail válido." else null) {
                AppTextField(
                    state = email,
                    placeholder = "Digite seu email",
                    error = emailInvalido,
                    keyboardType = KeyboardType.Email,
                )
            }
            AppCampo(rotulo = "Senha", erro = if (senhaVazia) "Informe sua senha." else null) {
                AppPasswordField(state = senha, placeholder = "Digite sua senha", error = senhaVazia)
            }
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                // shortcut: sem tela de recuperacao no prototipo; ligar quando o back end tiver o fluxo.
                TextButtonComponent(action = {}, text = "Esqueci minha senha", enable = true)
            }
            // Sempre ativo (primario cheio, como no Figma): desativado ele ficaria igual ao secundario.
            PrimaryButton(action = onEntrar, text = "ENTRAR", enable = true)
            HorizontalDivider(color = AppTheme.colors.outline)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Não tem uma conta?", style = AppTheme.typography.legenda, color = AppTheme.colors.onSurface)
                TextButtonComponent(action = onCriarConta, text = "Criar conta", enable = true)
            }
        }
    }
}

private const val FRACAO_LOGO = 0.4f

@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    AppTheme {
        LoginConteudo(
            email = TextFieldState(),
            senha = TextFieldState(),
            emailInvalido = false,
            senhaVazia = false,
            onEntrar = {},
            onCriarConta = {},
        )
    }
}

@Preview(showBackground = true, name = "Login - e-mail invalido")
@Composable
private fun LoginScreenErroPreview() {
    AppTheme {
        LoginConteudo(
            email = TextFieldState("mariana@"),
            senha = TextFieldState("12345678"),
            emailInvalido = true,
            senhaVazia = false,
            onEntrar = {},
            onCriarConta = {},
        )
    }
}
