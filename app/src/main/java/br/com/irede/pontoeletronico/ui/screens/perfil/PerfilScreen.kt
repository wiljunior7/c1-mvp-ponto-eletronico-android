package br.com.irede.pontoeletronico.ui.screens.perfil

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun PerfilScreen(
    modifier: Modifier = Modifier,
    onEditarPerfil: () -> Unit = {},
    viewModel: PerfilViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    PlaceholderScreen(titulo = "Meu perfil", modifier = modifier) {
        PrimaryButton(action = onEditarPerfil, text = "Editar perfil", enable = !uiState.carregando)
    }
}
