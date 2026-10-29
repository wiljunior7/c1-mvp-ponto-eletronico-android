package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Campo de texto do design system, com cores/forma lidas do AppTheme.
 *
 * Variacao padrao: digitacao normal. O tipo de teclado e configuravel pelo
 * parametro [keyboardType] (ex.: KeyboardType.Email, KeyboardType.Number).
 * Para senha, use [AppPasswordField].
 */
@Composable
fun AppTextField(
    state: TextFieldState,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    error: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
) {
    OutlinedTextField(
        state = state,
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        isError = error,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        shape = RoundedCornerShape(AppTheme.radius.radiusFull),
        colors = appTextFieldColors(),
        modifier = modifier.fillMaxWidth(),
    )
}

/**
 * Variacao de senha: oculta o texto por padrao e expoe um botao
 * "Mostrar"/"Ocultar" para revelar o conteudo. O teclado tambem e configuravel
 * via [keyboardType] (ex.: KeyboardType.NumberPassword para PIN).
 */
@Composable
fun AppPasswordField(
    state: TextFieldState,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    error: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Password,
) {
    var revelada by rememberSaveable { mutableStateOf(false) }
    OutlinedSecureTextField(
        state = state,
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        isError = error,
        textObfuscationMode =
            if (revelada) TextObfuscationMode.Visible else TextObfuscationMode.RevealLastTyped,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        trailingIcon = {
            TextButton(onClick = { revelada = !revelada }) {
                Text(
                    text = if (revelada) "Ocultar" else "Mostrar",
                    color = AppTheme.colors.primary,
                    style = AppTheme.typography.legenda,
                )
            }
        },
        shape = RoundedCornerShape(AppTheme.radius.radiusFull),
        colors = appTextFieldColors(),
        modifier = modifier.fillMaxWidth(),
    )
}

@Composable
private fun appTextFieldColors() =
    TextFieldDefaults.colors(
        focusedIndicatorColor = AppTheme.colors.primary,
        unfocusedIndicatorColor = AppTheme.colors.onSurface,
        errorIndicatorColor = AppTheme.colors.error,
    )

@Preview(showBackground = true)
@Composable
private fun AppTextFieldPreview() {
    val nomeState = rememberTextFieldState()
    val erroState = rememberTextFieldState()
    val senhaState = rememberTextFieldState()
    val pinState = rememberTextFieldState()

    AppTheme {
        Column(
            modifier = Modifier.padding(AppTheme.spacing.md),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm),
        ) {
            // Texto simples: usa o teclado padrao (KeyboardType.Text).
            AppTextField(
                state = nomeState,
                label = "Nome",
                placeholder = "Seu nome completo",
            )
            AppTextField(
                state = erroState,
                label = "Erro",
                placeholder = "Campo com erro",
                error = true,
            )
            AppPasswordField(
                state = senhaState,
                label = "Senha",
                placeholder = "MinhaSenha123",
            )
            AppPasswordField(
                state = pinState,
                label = "PIN",
                placeholder = "0000",
                keyboardType = KeyboardType.NumberPassword,
            )
        }
    }
}
