package br.com.irede.pontoeletronico.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Placeholder de tela usado enquanto a estrutura de navegacao e montada.
 * Cada tela real do prototipo substitui o conteudo deste composable depois.
 */
@Composable
fun PlaceholderScreen(
    titulo: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit = {},
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .padding(AppTheme.spacing.spacing24),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.spacing16, Alignment.CenterVertically),
    ) {
        Text(text = titulo, style = AppTheme.typography.titulo1, color = AppTheme.colors.onBackground)
        content()
    }
}
