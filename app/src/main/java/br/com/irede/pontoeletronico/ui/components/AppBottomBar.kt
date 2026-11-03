package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.PendingActions
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import br.com.irede.pontoeletronico.ui.themes.AppTheme

enum class Destination(
    val label: String,
    val icon: ImageVector,
) {
    Dia("Funcionários", Icons.Default.BusinessCenter),
    Registrar("Dia", Icons.Default.CalendarMonth),
    Historico("Histórico", Icons.Default.PendingActions),
}

@Composable
fun AppBottomBar() {
    val startDestination = Destination.Dia
    var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }

    Scaffold(
        bottomBar = {
            NavigationBar(windowInsets = NavigationBarDefaults.windowInsets, containerColor = AppTheme.colors.primary) {
                Destination.entries.forEachIndexed { index, destination ->
                    NavigationBarItem(
                        selected = selectedDestination == index,
                        onClick = { selectedDestination = index },
                        icon = { Icon(imageVector = destination.icon, contentDescription = null) },
                        label = { Text(destination.label) },
                        colors =
                            NavigationBarItemDefaults.colors(
                                selectedIconColor = AppTheme.colors.onPrimary,
                                selectedTextColor = AppTheme.colors.onPrimary,
                                unselectedIconColor = AppTheme.colors.onBackground,
                                unselectedTextColor = AppTheme.colors.onBackground,
                                indicatorColor = Color.Transparent,
                            ),
                    )
                }
            }
        },
    ) { contentPadding ->
        Box(
            modifier =
                Modifier
                    .padding(contentPadding)
                    .fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            Text(text = Destination.entries[selectedDestination].label)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun NavigationBarExamplePreview() {
    AppTheme {
        AppBottomBar()
    }
}
