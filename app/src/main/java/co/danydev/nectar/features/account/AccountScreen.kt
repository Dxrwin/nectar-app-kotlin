package co.danydev.nectar.features.account

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import co.danydev.nectar.ui.components.BottomNavBar
import co.danydev.nectar.ui.theme.TextPrimary

/**
 * Pantalla de Cuenta de Usuario
 * TODO: Implementar perfil de usuario, configuración y logout
 */
@Composable
fun AccountScreen(
    onNavigateToHome: () -> Unit = {},
    onNavigateToExplore: () -> Unit = {},
    onNavigateToCart: () -> Unit = {},
    onNavigateToFavourite: () -> Unit = {}
) {
    var selectedBottomItem by remember { mutableIntStateOf(4) } // Account está en índice 4

    Scaffold(
        bottomBar = {
            BottomNavBar(
                selectedItem = selectedBottomItem,
                onItemSelected = { index ->
                    selectedBottomItem = index
                    when (index) {
                        0 -> onNavigateToHome()
                        1 -> onNavigateToExplore()
                        2 -> onNavigateToCart()
                        3 -> onNavigateToFavourite()
                        4 -> {}
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Account Screen\n(Próximamente)",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
        }
    }
}

