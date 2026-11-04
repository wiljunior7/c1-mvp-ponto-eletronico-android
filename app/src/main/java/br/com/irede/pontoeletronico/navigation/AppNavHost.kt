package br.com.irede.pontoeletronico.navigation

feature/screen-splash
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.runtime.Composable
feature/Telas-fase-C
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.irede.pontoeletronico.session.DefaultSessionManager
import br.com.irede.pontoeletronico.session.SessionManager
import br.com.irede.pontoeletronico.ui.components.AppBottomBar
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
                Text(
                    text = "Tela de Login",
                    style = AppTheme.typography.titulo1,
                    color = AppTheme.colors.onBackground,
                )
            }
        }

        composable(AppRoutes.MAIN) {
            AppBottomBar()
        }
    }
}
