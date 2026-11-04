package br.com.irede.pontoeletronico.ui.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.irede.pontoeletronico.session.DefaultSessionManager
import br.com.irede.pontoeletronico.session.SessionManager
import br.com.irede.pontoeletronico.ui.themes.AppTheme
import kotlinx.coroutines.delay

/**
 * Tela de Abertura (Splash) com o logo da marca.
 */
@Composable
fun SplashScreen(
    sessionManager: SessionManager = DefaultSessionManager(),
    delayMillis: Long = 2000L,
    onNavigateToLogin: () -> Unit = {},
    onNavigateToMain: () -> Unit = {},
) {
    LaunchedEffect(Unit) {
        delay(delayMillis)
        if (sessionManager.hasActiveSession()) {
            onNavigateToMain()
        } else {
            onNavigateToLogin()
        }
    }

    Box(
        modifier =
            Modifier
                .fillMaxSize()
                .background(
                    brush =
                        Brush.verticalGradient(
                            colors =
                                listOf(
                                    AppTheme.colors.secondary,
                                    AppTheme.colors.primary,
                                ),
                        ),
                ),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(id = AppTheme.assets.logo),
            contentDescription = null,
            modifier = Modifier.size(width = 185.dp, height = 171.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SplashScreenPreview() {
    AppTheme {
        SplashScreen()
    }
}
