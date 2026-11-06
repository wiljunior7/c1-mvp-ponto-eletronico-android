package br.com.irede.pontoeletronico.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import br.com.irede.pontoeletronico.domain.model.RegistroDia
import br.com.irede.pontoeletronico.ui.components.AppBottomBar
import br.com.irede.pontoeletronico.ui.components.Destination
import br.com.irede.pontoeletronico.ui.screens.dia.DiaScreen
import br.com.irede.pontoeletronico.ui.screens.dia.PontoRegistradoScreen
import br.com.irede.pontoeletronico.ui.screens.dia.RegistroFalhouScreen
import br.com.irede.pontoeletronico.ui.screens.dia.RegistroPontoScreen
import br.com.irede.pontoeletronico.ui.screens.historico.ContestacaoAnaliseScreen
import br.com.irede.pontoeletronico.ui.screens.historico.HistoricoDetalheScreen
import br.com.irede.pontoeletronico.ui.screens.historico.HistoricoScreen
import br.com.irede.pontoeletronico.ui.screens.perfil.PerfilScreen

/**
 * App principal: Scaffold com a bottom bar nativa e um NavHost proprio para as
 * abas (Dia / Historico / Perfil) e suas telas de detalhe. A bottom bar e
 * dirigida pela rota atual deste NavController.
 */
@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    onSairDaConta: () -> Unit = {},
) {
    val tabController = rememberNavController()
    val backStackEntry by tabController.currentBackStackEntryAsState()
    val rotaAtual = backStackEntry?.destination?.route
    val abaSelecionada =
        Destination.entries.firstOrNull { it.route == rotaAtual } ?: Destination.Dia
    var diaSelecionado by remember { mutableStateOf<RegistroDia?>(null) }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            AppBottomBar(
                selected = abaSelecionada,
                onSelect = { destino ->
                    tabController.navigate(destino.route) {
                        // Mantem uma unica copia de cada aba e preserva o estado ao alternar.
                        popUpTo(tabController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
            )
        },
    ) { innerPadding ->
        NavHost(
            navController = tabController,
            startDestination = Destination.Dia.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(Destination.Dia.route) {
                DiaScreen(onRegistroPonto = { tabController.navigate(Routes.REGISTRO_PONTO) })
            }
            composable(Routes.REGISTRO_PONTO) {
                RegistroPontoScreen(
                    onPontoRegistrado = { tabController.navigate(Routes.PONTO_REGISTRADO) },
                    onRegistroFalhou = { tabController.navigate(Routes.REGISTRO_FALHOU) },
                    onVoltar = { tabController.popBackStack() },
                )
            }
            composable(Routes.PONTO_REGISTRADO) {
                PontoRegistradoScreen(
                    onConcluir = { tabController.popBackStack(Destination.Dia.route, inclusive = false) },
                )
            }
            composable(Routes.REGISTRO_FALHOU) {
                RegistroFalhouScreen(
                    onConcluir = { tabController.popBackStack(Destination.Dia.route, inclusive = false) },
                )
            }
            composable(Destination.Historico.route) {
                HistoricoScreen(onDetalhe = { dia ->
                    diaSelecionado = dia
                    tabController.navigate(Routes.HISTORICO_DETALHE)
                })
            }
            composable(Routes.HISTORICO_DETALHE) {
                diaSelecionado?.let { dia ->
                    HistoricoDetalheScreen(
                        dia = dia,
                        onContestar = { tabController.navigate(Routes.CONTESTACAO_ANALISE) },
                        onVoltar = { tabController.popBackStack() },
                    )
                }
            }
            composable(Routes.CONTESTACAO_ANALISE) {
                ContestacaoAnaliseScreen(
                    onConcluir = { tabController.popBackStack(Destination.Historico.route, inclusive = false) },
                )
            }
            composable(Destination.Perfil.route) {
                PerfilScreen(onSairDaConta = onSairDaConta)
            }
        }
    }
}
