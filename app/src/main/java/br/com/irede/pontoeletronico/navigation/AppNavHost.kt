package br.com.irede.pontoeletronico.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.irede.pontoeletronico.di.AppViewModelProvider
import br.com.irede.pontoeletronico.session.DefaultSessionManager
import br.com.irede.pontoeletronico.session.SessionManager
import br.com.irede.pontoeletronico.ui.components.AppBottomBar
import br.com.irede.pontoeletronico.ui.components.Destination
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.screens.dia.DiaRoute
import br.com.irede.pontoeletronico.ui.screens.historico.HistoricoScreen
import br.com.irede.pontoeletronico.ui.screens.perfil.PerfilScreen
import br.com.irede.pontoeletronico.ui.splash.SplashScreen
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Grafo principal de navegação do aplicativo.
 * A rota de início (startDestination) é a Splash screen.
 */
@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    sessionManager: SessionManager = DefaultSessionManager(),
    startDestination: String = AppRoutes.SPLASH,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier,
    ) {
        composable(AppRoutes.SPLASH) {
            SplashScreen(
                sessionManager = sessionManager,
                onNavigateToLogin = {
                    navController.navigate(AppRoutes.LOGIN) {
                        popUpTo(AppRoutes.SPLASH) { inclusive = true }
                    }
                },
                onNavigateToMain = {
                    navController.navigate(AppRoutes.MAIN) {
                        popUpTo(AppRoutes.SPLASH) { inclusive = true }
                    }
                },
            )
        }

        composable(AppRoutes.LOGIN) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
                ) {
                    Text(
                        text = "Tela de Login",
                        style = AppTheme.typography.titulo1,
                        color = AppTheme.colors.onBackground,
                    )
                    // Botao temporario: enquanto nao ha integracao de login (#29/#41),
                    // navega direto para a tela inicial (MAIN).
                    PrimaryButton(
                        action = {
                            navController.navigate(AppRoutes.MAIN) {
                                popUpTo(AppRoutes.LOGIN) { inclusive = true }
                            }
                        },
                        text = "Entrar",
                        enable = true,
                    )
                }
            }
        }

        composable(AppRoutes.MAIN) {
            var abaSelecionada by rememberSaveable { mutableStateOf(Destination.Dia) }
            Scaffold(
                bottomBar = {
                    AppBottomBar(
                        selected = abaSelecionada,
                        onSelect = { abaSelecionada = it },
                    )
                },
            ) { innerPadding ->
                val conteudoModifier = Modifier.padding(innerPadding)
                when (abaSelecionada) {
                    Destination.Dia -> {
                        DiaRoute(modifier = conteudoModifier)
                    }

                    // Detalhe do Registro (#34) ainda nao e rota; callback no-op por ora.
                    Destination.Historico -> {
                        HistoricoScreen(
                            onDetalhe = {},
                            modifier = conteudoModifier,
                            viewModel = viewModel(factory = AppViewModelProvider.Factory),
                        )
                    }

                    Destination.Perfil -> {
                        PerfilScreen(modifier = conteudoModifier)
                    }
                }
            }
        }
    }
}
