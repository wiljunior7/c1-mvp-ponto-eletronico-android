package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Componente de Texto
 */
@Composable
fun TextFieldComponent(
    state: TextFieldState,
    label: String,
    placeholder: String,
    error: Boolean,
    hidden: Boolean,
) {
    OutlinedSecureTextField(
        state = state,
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        isError = error,
        textObfuscationMode = if (hidden) TextObfuscationMode.RevealLastTyped else TextObfuscationMode.Visible,
        shape = AppTheme.shapes.large,
        colors =
            TextFieldDefaults.colors(
                focusedIndicatorColor = AppTheme.colors.primary,
                unfocusedIndicatorColor = AppTheme.colors.onSurface,
                errorIndicatorColor = AppTheme.colors.error,
            ),
        modifier = Modifier.fillMaxWidth(),
    )
}

@Preview(showBackground = true)
@Composable
fun TextInputsPreview() {
    val emailState = rememberTextFieldState()
    val passwordState = rememberTextFieldState()

    AppTheme {
        Column(
            modifier = Modifier.padding(AppTheme.spacing.md),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs),
        ) {
            TextFieldComponent(emailState, "Email", "MeuEmail@email.com", false, false)
            TextFieldComponent(emailState, "Erro", "Campo com erro", true, false)
            TextFieldComponent(passwordState, "Senha", "MinhaSenha123", false, true)
        }
    }
}
