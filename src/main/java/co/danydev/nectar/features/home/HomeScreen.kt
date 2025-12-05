package co.danydev.nectar.features.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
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
import co.danydev.nectar.features.product.data.models.Category
import co.danydev.nectar.features.product.data.models.Product
import co.danydev.nectar.ui.components.BannerCarousel
import co.danydev.nectar.ui.components.BannerData
import co.danydev.nectar.ui.components.BottomNavBar
import co.danydev.nectar.ui.components.CategoryCard
import co.danydev.nectar.ui.components.ProductCard
import co.danydev.nectar.ui.components.SearchBar
import co.danydev.nectar.ui.components.SectionHeader
import co.danydev.nectar.ui.theme.NectarGreen
import co.danydev.nectar.ui.theme.TextPrimary

/**
 * Pantalla principal de Home
 */
@Composable
fun HomeScreen(
    onNavigateToExplore: () -> Unit = {},
    onNavigateToCart: () -> Unit = {},
    onNavigateToFavourite: () -> Unit = {},
    onNavigateToAccount: () -> Unit = {},
    onNavigateToProduct: (Product) -> Unit = {}
) {
    var selectedBottomItem by remember { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }

    val banners = remember {
        listOf(
            BannerData(
                imageRes = R.drawable.bg_onbording,
                title = "Fresh Vegetables",
                subtitle = "Get Up To 40% OFF"
            ),
            BannerData(
                imageRes = R.drawable.bg_onbording,
                title = "Fresh Fruits",
                subtitle = "Get Up To 30% OFF"
            ),
            BannerData(
                imageRes = R.drawable.bg_onbording,
                title = "Organic Food",
                subtitle = "Get Up To 25% OFF"
            )
        )
    }

    val exclusiveOffers = remember {
        listOf(
            Product(
                id = 1,
                name = "Organic Bananas",
                quantity = "7pcs, Priceg",
                price = "$4.99",
                imageRes = R.drawable.ic_banana
            ),
            Product(
                id = 2,
                name = "Red Apple",
                quantity = "1kg, Priceg",
                price = "$4.99",
                imageRes = R.drawable.ic_apple
            )
        )
    }

    val bestSelling = remember {
        listOf(
            Product(
                id = 3,
                name = "Bell Pepper Red",
                quantity = "1kg, Priceg",
                price = "$4.99",
                imageRes = R.drawable.ic_bell_pepper
            ),
            Product(
                id = 4,
                name = "Ginger",
                quantity = "250gm, Priceg",
                price = "$4.99",
                imageRes = R.drawable.ic_ginger
            )
        )
    }

    val categories = remember {
        listOf(
            Category(
                id = 1,
                name = "Pulses",
                imageRes = R.drawable.ic_pulses,
                backgroundColor = Color(0xFFF8A44C)
            ),
            Category(
                id = 2,
                name = "Rice",
                imageRes = R.drawable.ic_rice,
                backgroundColor = NectarGreen
            )
        )
    }

    val groceryProducts = remember {
        listOf(
            Product(
                id = 5,
                name = "Beef Bone",
                quantity = "1kg, Priceg",
                price = "$4.99",
                imageRes = R.drawable.ic_beef
            ),
            Product(
                id = 6,
                name = "Broiler Chicken",
                quantity = "1kg, Priceg",
                price = "$4.99",
                imageRes = R.drawable.ic_chicken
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
                        0 -> {}
                        1 -> onNavigateToExplore()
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
                .verticalScroll(rememberScrollState())
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Logo carrot
                androidx.compose.foundation.Image(
                    painter = androidx.compose.ui.res.painterResource(id = R.drawable.ic_carrot),
                    contentDescription = "Nectar Logo",
                    modifier = Modifier.size(48.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Location",
                        tint = TextPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Dhaka, Banassre",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Barra de búsqueda
            SearchBar(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Banner carousel
            BannerCarousel(banners = banners)

            Spacer(modifier = Modifier.height(24.dp))

            // Sección "Exclusive Offer"
            SectionHeader(
                title = "Exclusive Offer",
                onSeeAllClick = { /* Navegar a ver todos */ },
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp)
            ) {
                items(exclusiveOffers) { product ->
                    ProductCard(
                        imageRes = product.imageRes,
                        name = product.name,
                        quantity = product.quantity,
                        price = product.price,
                        onAddClick = { /* Agregar al carrito */ },
                        onProductClick = {
                            onNavigateToProduct(product)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Sección "Best Selling"
            SectionHeader(
                title = "Best Selling",
                onSeeAllClick = { /* Navegar a ver todos */ },
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp)
            ) {
                items(bestSelling) { product ->
                    ProductCard(
                        imageRes = product.imageRes,
                        name = product.name,
                        quantity = product.quantity,
                        price = product.price,
                        onAddClick = { /* Agregar al carrito */ },
                        onProductClick = {
                            onNavigateToProduct(product)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Sección "Groceries"
            SectionHeader(
                title = "Groceries",
                onSeeAllClick = { /* Navegar a ver todos */ },
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Categorías de groceries
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp)
            ) {
                items(categories) { category ->
                    CategoryCard(
                        imageRes = category.imageRes,
                        title = category.name,
                        backgroundColor = category.backgroundColor,
                        onClick = { /* Navegar a categoría */ },
                        modifier = Modifier.width(248.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Productos de groceries
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp)
            ) {
                items(groceryProducts) { product ->
                    ProductCard(
                        imageRes = product.imageRes,
                        name = product.name,
                        quantity = product.quantity,
                        price = product.price,
                        onAddClick = { /* Agregar al carrito */ },
                        onProductClick = {
                            onNavigateToProduct(product)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

