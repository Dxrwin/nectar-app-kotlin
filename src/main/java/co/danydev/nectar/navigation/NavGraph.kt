package co.danydev.nectar.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import co.danydev.nectar.features.product.data.models.Product
import co.danydev.nectar.features.account.AccountScreen
import co.danydev.nectar.features.auth.LoginScreen
import co.danydev.nectar.features.auth.SignUpScreen
import co.danydev.nectar.features.cart.CartScreen
import co.danydev.nectar.features.explore.ExploreScreen
import co.danydev.nectar.features.favourite.FavouriteScreen
import co.danydev.nectar.features.home.HomeScreen
import co.danydev.nectar.features.onboarding.OnboardingScreen
import co.danydev.nectar.features.product.ProductDetailScreen
import co.danydev.nectar.features.splash.SplashScreen

/**
 * Rutas de navegación de la app
 * Contiene todas las rutas como constantes para evitar errores de tipeo
 */
object Routes {
    const val SPLASH = "splash"
    const val ONBOARDING = "onboarding"
    const val LOGIN = "login"
    const val SIGN_UP = "signup"
    const val HOME = "home"
    const val PRODUCT_DETAIL = "product_detail/{productId}"
    const val EXPLORE = "explore"
    const val CART = "cart"
    const val FAVOURITE = "favourite"
    const val ACCOUNT = "account"
    
    fun productDetail(productId: Int) = "product_detail/$productId"
}

/**
 * Grafo de Navegación Principal
 * Define cómo se conectan todas las pantallas de la app
 * 
 * @param navController: Controlador de navegación
 * @param startDestination: Pantalla inicial (por defecto: Splash)
 */
@Composable
fun NectarNavGraph(
    navController: NavHostController,
    startDestination: String = Routes.SPLASH
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Splash Screen
        composable(Routes.SPLASH) {
            SplashScreen(
                onNavigateToOnboarding = {
                    // Navega a Onboarding y elimina Splash del stack
                    navController.navigate(Routes.ONBOARDING) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        // Onboarding Screen
        composable(Routes.ONBOARDING) {
            OnboardingScreen(
                onGetStarted = {
                    // Navega a Login
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.ONBOARDING) { inclusive = true }
                    }
                }
            )
        }

        // Login Screen
        composable(Routes.LOGIN) {
            LoginScreen(
                onNavigateToSignUp = {
                    // Navega a Sign Up
                    navController.navigate(Routes.SIGN_UP)
                },
                onLoginSuccess = {
                    // Navega al Home
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        // Sign Up Screen
        composable(Routes.SIGN_UP) {
            SignUpScreen(
                onNavigateToLogin = {
                    // Vuelve a Login
                    navController.popBackStack()
                },
                onSignUpSuccess = {
                    // Navega al Home después de registrarse
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.SIGN_UP) { inclusive = true }
                    }
                }
            )
        }

        // Home Screen
        composable(Routes.HOME) {
            HomeScreen(
                onNavigateToExplore = {
                    navController.navigate(Routes.EXPLORE)
                },
                onNavigateToCart = {
                    navController.navigate(Routes.CART)
                },
                onNavigateToFavourite = {
                    navController.navigate(Routes.FAVOURITE)
                },
                onNavigateToAccount = {
                    navController.navigate(Routes.ACCOUNT)
                },
                onNavigateToProduct = { product ->
                    navController.currentBackStackEntry?.savedStateHandle?.set("product", product)
                    navController.navigate(Routes.productDetail(product.id))
                }
            )
        }

        // Product Detail Screen
        composable(
            route = Routes.PRODUCT_DETAIL,
            arguments = listOf(
                navArgument("productId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            // Recuperamos el producto del savedStateHandle
            val product = navController.previousBackStackEntry
                ?.savedStateHandle
                ?.get<Product>("product")
            
            if (product != null) {
                ProductDetailScreen(
                    product = product,
                    onNavigateBack = {
                        navController.popBackStack()
                    },
                    onAddToBasket = { quantity ->
                        // TODO: Agregar al carrito
                        navController.popBackStack()
                    }
                )
            }
        }

        // Explore Screen
        composable(Routes.EXPLORE) {
            ExploreScreen(
                onNavigateToHome = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                },
                onNavigateToCart = {
                    navController.navigate(Routes.CART)
                },
                onNavigateToFavourite = {
                    navController.navigate(Routes.FAVOURITE)
                },
                onNavigateToAccount = {
                    navController.navigate(Routes.ACCOUNT)
                },
                onCategoryClick = { categoryId ->
                    // TODO: Navegar a la pantalla de productos de la categoría
                }
            )
        }

        // Cart Screen
        composable(Routes.CART) {
            CartScreen(
                onNavigateToHome = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                },
                onNavigateToExplore = {
                    navController.navigate(Routes.EXPLORE)
                },
                onNavigateToFavourite = {
                    navController.navigate(Routes.FAVOURITE)
                },
                onNavigateToAccount = {
                    navController.navigate(Routes.ACCOUNT)
                }
            )
        }

        // Favourite Screen
        composable(Routes.FAVOURITE) {
            FavouriteScreen(
                onNavigateToHome = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                },
                onNavigateToExplore = {
                    navController.navigate(Routes.EXPLORE)
                },
                onNavigateToCart = {
                    navController.navigate(Routes.CART)
                },
                onNavigateToAccount = {
                    navController.navigate(Routes.ACCOUNT)
                }
            )
        }

        // Account Screen
        composable(Routes.ACCOUNT) {
            AccountScreen(
                onNavigateToHome = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                },
                onNavigateToExplore = {
                    navController.navigate(Routes.EXPLORE)
                },
                onNavigateToCart = {
                    navController.navigate(Routes.CART)
                },
                onNavigateToFavourite = {
                    navController.navigate(Routes.FAVOURITE)
                }
            )
        }
    }
}

