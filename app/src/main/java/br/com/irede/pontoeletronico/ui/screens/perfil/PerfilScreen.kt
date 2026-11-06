package br.com.irede.pontoeletronico.ui.screens.perfil

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.irede.pontoeletronico.R
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.themes.AppTheme

@Composable
fun PerfilScreen(
    modifier: Modifier = Modifier,
    onEditarPerfil: () -> Unit = {},
    onSairDaConta: () -> Unit = {},
    viewModel: PerfilViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    val usuario = uiState.usuario

    Column(
        modifier =
            modifier
                .fillMaxSize()
                .padding(AppTheme.spacing.lg),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
    ) {
        Text(text = "Meu perfil", style = AppTheme.typography.titulo1)

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center,
        ) {
            FotoPerfil()
        }

        CampoPerfil(titulo = "Nome completo", valor = usuario?.nome.orEmpty())
        CampoPerfil(titulo = "E-mail", valor = usuario?.email.orEmpty())
        CampoPerfil(titulo = "Cargo", valor = usuario?.cargo.orEmpty())

        Spacer(Modifier.weight(1f))

        PrimaryButton(
            action = onEditarPerfil,
            text = "Editar perfil",
            enable = !uiState.carregando,
        )
        PrimaryButton(
            action = { viewModel.sair(onConcluido = onSairDaConta) },
            text = "Sair da conta",
            enable = !uiState.carregando,
        )
    }
}

@Composable
private fun CampoPerfil(
    titulo: String,
    valor: String,
) {
    Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs)) {
        Text(text = titulo, style = AppTheme.typography.titulo3)
        OutlinedCard(
            modifier = Modifier.fillMaxWidth(),
            shape = CircleShape,
        ) {
            Text(
                text = valor,
                modifier =
                    Modifier.padding(
                        horizontal = AppTheme.spacing.md,
                        vertical = AppTheme.spacing.sm,
                    ),
            )
        }
    }
}

@Composable
private fun FotoPerfil(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.ic_launcher_foreground),
        contentDescription = "Foto de perfil",
        contentScale = ContentScale.Crop,
        modifier =
            modifier
                .size(120.dp)
                .clip(CircleShape),
    )
}

@Preview
@Composable
fun PefilScreenPreview() {
    AppTheme {
        PerfilScreen()
    }
}
