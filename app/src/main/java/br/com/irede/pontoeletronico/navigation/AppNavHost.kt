    package br.com.irede.pontoeletronico.navigation

    import androidx.compose.runtime.Composable
    import androidx.navigation.NavHostController
    import androidx.navigation.compose.NavHost
    import androidx.navigation.compose.composable
    import androidx.navigation.compose.rememberNavController
    import br.com.irede.pontoeletronico.ui.screens.auth.CadastroScreen
    import br.com.irede.pontoeletronico.ui.screens.auth.CadastroSucessoScreen
    import br.com.irede.pontoeletronico.ui.screens.auth.LoginScreen

    /**
     * NavHost raiz do app. Separa o fluxo de autenticacao (sem bottom bar) do
     * app principal (rota MAIN), que tem sua propria navegacao por abas em
     * [MainScreen].
     */
    @Composable
    fun AppNavHost(navController: NavHostController = rememberNavController()) {
        NavHost(navController = navController, startDestination = Routes.LOGIN) {
            composable(Routes.LOGIN) {
                LoginScreen(
                    onEntrar = {
                        navController.navigate(Routes.MAIN) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    },
                    onCriarConta = { navController.navigate(Routes.CADASTRO) },
                )
            }
            composable(Routes.CADASTRO) {
                CadastroScreen(
                    onContaCriada = { navController.navigate(Routes.CADASTRO_SUCESSO) },
                    onVoltar = { navController.popBackStack() },
                )
            }
            composable(Routes.CADASTRO_SUCESSO) {
                CadastroSucessoScreen(
                    onConcluir = {
                        navController.navigate(Routes.MAIN) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    },
                )
            }
            composable(Routes.MAIN) {
                MainScreen(
                    onSairDaConta = {
                        navController.navigate(Routes.LOGIN) {
                            popUpTo(navController.graph.id) { inclusive = true }
                        }
                    },
                )
            }
        }
    }
