package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Abas da navegacao principal, espelhando a bottom bar do Figma
 * (Dia, Historico, Perfil).
 */
enum class Destination(
    val label: String,
    val icon: ImageVector,
    val route: String,
) {
    Dia("Dia", Icons.Default.CalendarMonth, "dia"),
    Historico("Histórico", Icons.AutoMirrored.Filled.ReceiptLong, "historico"),
    Perfil("Perfil", Icons.Default.Person, "perfil"),
}

/**
 * Bottom bar nativa (Material3 NavigationBar) com estado hoisted: quem usa
 * controla a aba selecionada e reage a troca via onSelect. Isso permite
 * liga-la diretamente ao NavController na navegacao do app.
 */
@Composable
fun AppBottomBar(
    selected: Destination,
    onSelect: (Destination) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationBar(
        modifier = modifier,
        containerColor = AppTheme.colors.primary,
        windowInsets = NavigationBarDefaults.windowInsets,
    ) {
        Destination.entries.forEach { destination ->
            NavigationBarItem(
                selected = selected == destination,
                onClick = { onSelect(destination) },
                icon = { Icon(imageVector = destination.icon, contentDescription = destination.label) },
                label = { Text(destination.label) },
                colors =
                    NavigationBarItemDefaults.colors(
                        selectedIconColor = AppTheme.colors.onPrimary,
                        selectedTextColor = AppTheme.colors.onPrimary,
                        unselectedIconColor = AppTheme.colors.onPrimary.copy(alpha = 0.6f),
                        unselectedTextColor = AppTheme.colors.onPrimary.copy(alpha = 0.6f),
                        indicatorColor = Color.Transparent,
                    ),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AppBottomBarPreview() {
    AppTheme {
        var selected by remember { mutableStateOf(Destination.Dia) }
        AppBottomBar(selected = selected, onSelect = { selected = it })
    }
}
