package br.com.irede.pontoeletronico.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import br.com.irede.pontoeletronico.ui.components.AppBotaoVoltar
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Confirmacao "Conta criada com sucesso!" (Figma): icone de check, titulo,
 * descricao e FAZER LOGIN, que volta ao Login (assim como a seta).
 */
@Composable
fun CadastroSucessoScreen(
    onConcluir: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(AppTheme.colors.background)
                .padding(AppTheme.spacing.lg),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
    ) {
        AppBotaoVoltar(onClick = onConcluir, modifier = Modifier.align(Alignment.Start))
        Spacer(modifier = Modifier.height(AppTheme.spacing.xl))
        Icon(
            imageVector = Icons.Outlined.CheckCircle,
            contentDescription = null,
            tint = AppTheme.colors.primary,
            modifier = Modifier.fillMaxWidth(FRACAO_ICONE).aspectRatio(1f),
        )
        Text(
            text = "Conta criada\ncom sucesso!",
            style = AppTheme.typography.hora,
            color = AppTheme.colors.onBackground,
            textAlign = TextAlign.Center,
        )
        Text(
            text = "Agora você já pode acessar\no aplicativo",
            style = AppTheme.typography.titulo3,
            color = AppTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(AppTheme.spacing.xl))
        PrimaryButton(action = onConcluir, text = "FAZER LOGIN", enable = true)
    }
}

private const val FRACAO_ICONE = 0.45f

@Preview(showBackground = true)
@Composable
private fun CadastroSucessoScreenPreview() {
    AppTheme {
        CadastroSucessoScreen(onConcluir = {})
    }
}
