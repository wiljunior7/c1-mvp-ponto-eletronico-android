package br.com.irede.pontoeletronico.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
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
import br.com.irede.pontoeletronico.ui.screens.auth.CadastroScreen
import br.com.irede.pontoeletronico.ui.screens.auth.CadastroSucessoScreen
import br.com.irede.pontoeletronico.ui.screens.auth.LoginScreen
import br.com.irede.pontoeletronico.ui.screens.dia.DiaRoute
import br.com.irede.pontoeletronico.ui.screens.historico.HistoricoRoute
import br.com.irede.pontoeletronico.ui.screens.perfil.PerfilScreen
import br.com.irede.pontoeletronico.ui.splash.SplashScreen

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
            LoginScreen(
                onEntrar = {
                    navController.navigate(AppRoutes.MAIN) {
                        popUpTo(AppRoutes.LOGIN) { inclusive = true }
                    }
                },
                onCriarConta = { navController.navigate(AppRoutes.CADASTRO) },
                viewModel = viewModel(factory = AppViewModelProvider.Factory),
            )
        }

        composable(AppRoutes.CADASTRO) {
            CadastroScreen(
                onContaCriada = {
                    navController.navigate(AppRoutes.CADASTRO_SUCESSO) {
                        popUpTo(AppRoutes.CADASTRO) { inclusive = true }
                    }
                },
                onVoltar = { navController.popBackStack() },
                viewModel = viewModel(factory = AppViewModelProvider.Factory),
            )
        }

        composable(AppRoutes.CADASTRO_SUCESSO) {
            CadastroSucessoScreen(onConcluir = { navController.popBackStack(AppRoutes.LOGIN, inclusive = false) })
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

                    Destination.Historico -> {
                        HistoricoRoute(modifier = conteudoModifier)
                    }

                    Destination.Perfil -> {
                        PerfilScreen(
                            modifier = conteudoModifier,
                            viewModel = viewModel(factory = AppViewModelProvider.Factory),
                            onSairDaConta = {
                                navController.navigate(AppRoutes.LOGIN) {
                                    popUpTo(AppRoutes.MAIN) { inclusive = true }
                                }
                            },
                        )
                    }
                }
            }
        }
    }
}
