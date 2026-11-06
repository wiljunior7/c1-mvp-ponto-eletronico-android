package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Componentes Botões para import com varições primária, secundária e texto, Além de preview para visualização dos componentes
 */
@Composable
fun PrimaryButton(
    action: () -> Unit,
    text: String,
    enable: Boolean,
) {
    Button(
        onClick = action,
        enabled = enable,
        colors =
            ButtonDefaults.buttonColors(
                containerColor = AppTheme.colors.primary,
                contentColor = AppTheme.colors.onPrimary,
                disabledContainerColor = AppTheme.colors.background,
                disabledContentColor = AppTheme.colors.onBackground,
            ),
        border = BorderStroke(width = 1.dp, color = AppTheme.colors.primary),
        // Figma (Button / Style=Primary): pilula, rotulo Bold 14 e respiro vertical.
        shape = RoundedCornerShape(AppTheme.radius.radiusFull),
        contentPadding = PaddingValues(horizontal = AppTheme.spacing.lg, vertical = AppTheme.spacing.md),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(text = text, style = AppTheme.typography.botao)
    }
}

@Composable
fun SecundaryButton(
    action: () -> Unit,
    text: String,
    enable: Boolean,
) {
    Button(
        onClick = action,
        enabled = enable,
        colors =
            ButtonDefaults.buttonColors(
                containerColor = AppTheme.colors.background,
                contentColor = AppTheme.colors.primary,
                disabledContainerColor = AppTheme.colors.onSurface,
                disabledContentColor = AppTheme.colors.surface,
            ),
        border = BorderStroke(width = 1.dp, color = if (enable) AppTheme.colors.primary else Color.Transparent),
        shape = AppTheme.shapes.small,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(text = text, style = AppTheme.typography.titulo2)
    }
}

@Composable
fun TextButtonComponent(
    action: () -> Unit,
    text: String,
    enable: Boolean,
) {
    TextButton(
        onClick = action,
        enabled = enable,
        colors =
            ButtonDefaults.textButtonColors(
                contentColor = AppTheme.colors.primary,
                disabledContentColor = AppTheme.colors.onSurface,
            ),
    ) {
        Text(text = text, style = AppTheme.typography.texto, textDecoration = TextDecoration.Underline)
    }
}

@Preview(showBackground = true)
@Composable
fun ButtonsPreview() {
    AppTheme {
        Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md), modifier = Modifier.padding(AppTheme.spacing.sm)) {
            Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs)) {
                Text(text = "Botões Primários")
                Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs)) {
                    Box(modifier = Modifier.width(150.dp)) {
                        PrimaryButton({ print("1") }, "Entrar", true)
                    }
                    Box(modifier = Modifier.width(150.dp)) {
                        PrimaryButton({ print("2") }, "Entrar", false)
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs)) {
                Text(text = "Botões Secundários")
                Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs)) {
                    Box(modifier = Modifier.width(150.dp)) {
                        SecundaryButton({ print("3") }, "Entrar", true)
                    }
                    Box(modifier = Modifier.width(150.dp)) {
                        SecundaryButton({ print("4") }, "Entrar", false)
                    }
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs)) {
                Text(text = "Botões de Texto")
                Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs)) {
                    TextButtonComponent({ print("5") }, "Entrar", true)
                    TextButtonComponent({ print("6") }, "Entrar", false)
                }
            }
        }
    }
}
