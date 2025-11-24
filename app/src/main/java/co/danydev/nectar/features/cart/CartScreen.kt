package co.danydev.nectar.features.cart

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
 * Pantalla de Carrito de Compras
 * TODO: Implementar funcionalidad completa del carrito
 */
@Composable
fun CartScreen(
    onNavigateToHome: () -> Unit = {},
    onNavigateToExplore: () -> Unit = {},
    onNavigateToFavourite: () -> Unit = {},
    onNavigateToAccount: () -> Unit = {}
) {
    var selectedBottomItem by remember { mutableIntStateOf(2) } // Cart está en índice 2

    Scaffold(
        bottomBar = {
            BottomNavBar(
                selectedItem = selectedBottomItem,
                onItemSelected = { index ->
                    selectedBottomItem = index
                    when (index) {
                        0 -> onNavigateToHome()
                        1 -> onNavigateToExplore()
                        2 -> {}
                        3 -> onNavigateToFavourite()
                        4 -> onNavigateToAccount()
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
                text = "Cart Screen\n(Próximamente)",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
        }
    }
}

