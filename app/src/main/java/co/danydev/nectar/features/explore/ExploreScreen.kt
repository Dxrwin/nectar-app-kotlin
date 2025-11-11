package co.danydev.nectar.features.explore

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.danydev.nectar.R
import co.danydev.nectar.ui.components.BottomNavBar
import co.danydev.nectar.ui.components.CategoryCardLarge
import co.danydev.nectar.ui.components.SearchBar
import co.danydev.nectar.ui.theme.TextPrimary

data class ExploreCategory(
    val id: Int,
    val name: String,
    val imageRes: Int,
    val backgroundColor: Color,
    val borderColor: Color
)

/**
 * Pantalla de Explore (Find Products)
 * Muestra todas las categorías de productos disponibles
 */
@Composable
fun ExploreScreen(
    onNavigateToHome: () -> Unit = {},
    onNavigateToCart: () -> Unit = {},
    onNavigateToFavourite: () -> Unit = {},
    onNavigateToAccount: () -> Unit = {},
    onCategoryClick: (Int) -> Unit = {}
) {
    var selectedBottomItem by remember { mutableIntStateOf(1) } // Explore está en índice 1
    var searchQuery by remember { mutableStateOf("") }

    // Categorías de ejemplo - En producción vendrían de un ViewModel
    val categories = remember {
        listOf(
            ExploreCategory(
                id = 1,
                name = "Fresh Fruits\n& Vegetable",
                imageRes = R.drawable.ic_vegetables,
                backgroundColor = Color(0xFFE9F7F2),
                borderColor = Color(0xFF53B175)
            ),
            ExploreCategory(
                id = 2,
                name = "Cooking Oil\n& Ghee",
                imageRes = R.drawable.ic_cokkin,
                backgroundColor = Color(0xFFFEF6ED),
                borderColor = Color(0xFFF8A44C)
            ),
            ExploreCategory(
                id = 3,
                name = "Meat & Fish",
                imageRes = R.drawable.ic_meat,
                backgroundColor = Color(0xFFFDE8E4),
                borderColor = Color(0xFFF7A593)
            ),
            ExploreCategory(
                id = 4,
                name = "Bakery & Snacks",
                imageRes = R.drawable.ic_kaery,
                backgroundColor = Color(0xFFF4EBF7),
                borderColor = Color(0xFFD3B0E0)
            ),
            ExploreCategory(
                id = 5,
                name = "Dairy & Eggs",
                imageRes = R.drawable.ic_egge,
                backgroundColor = Color(0xFFFFF9E6),
                borderColor = Color(0xFFFDE598)
            ),
            ExploreCategory(
                id = 6,
                name = "Beverages",
                imageRes = R.drawable.ic_beavver,
                backgroundColor = Color(0xFFEDF7FC),
                borderColor = Color(0xFFB7DFF5)
            )
        )
    }

    Scaffold(
        bottomBar = {
            BottomNavBar(
                selectedItem = selectedBottomItem,
                onItemSelected = { index ->
                    selectedBottomItem = index
                    when (index) {
                        0 -> onNavigateToHome()
                        1 -> {}
                        2 -> onNavigateToCart()
                        3 -> onNavigateToFavourite()
                        4 -> onNavigateToAccount()
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Título
            Text(
                text = "Find Products",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(20.dp))

            SearchBar(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = "Search Store"
            )

            Spacer(modifier = Modifier.height(24.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(categories) { category ->
                    CategoryCardLarge(
                        imageRes = category.imageRes,
                        title = category.name,
                        backgroundColor = category.backgroundColor,
                        borderColor = category.borderColor,
                        onClick = { onCategoryClick(category.id) }
                    )
                }
            }
        }
    }
}

