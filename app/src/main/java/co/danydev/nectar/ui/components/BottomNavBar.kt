package co.danydev.nectar.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.danydev.nectar.R
import co.danydev.nectar.ui.theme.BackgroundWhite
import co.danydev.nectar.ui.theme.NectarGreen
import co.danydev.nectar.ui.theme.TextPrimary
import co.danydev.nectar.ui.theme.TextSecondary

data class BottomNavItem(
    val title: String,
    val iconRes: Int,
    val route: String
)

/**
 * Barra de navegación inferior
 */
@Composable
fun BottomNavBar(
    selectedItem: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        BottomNavItem("Shop", R.drawable.ic_shop, "shop"),
        BottomNavItem("Explore", R.drawable.ic_explore, "explore"),
        BottomNavItem("Cart", R.drawable.ic_cart, "cart"),
        BottomNavItem("Favourite", R.drawable.ic_favorite, "favourite"),
        BottomNavItem("Account", R.drawable.ic_account, "account")
    )

    NavigationBar(
        modifier = modifier,
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                icon = {
                    Image(
                        painter = painterResource(id = item.iconRes),
                        contentDescription = item.title,
                        modifier = Modifier.size(24.dp),
                        colorFilter = ColorFilter.tint(
                            if (selectedItem == index) NectarGreen else TextPrimary
                        )
                    )
                },
                label = {
                    Text(
                        text = item.title,
                        fontSize = 12.sp
                    )
                },
                selected = selectedItem == index,
                onClick = { onItemSelected(index) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = NectarGreen,
                    selectedTextColor = NectarGreen,
                    unselectedIconColor = TextPrimary,
                    unselectedTextColor = TextSecondary,
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}

