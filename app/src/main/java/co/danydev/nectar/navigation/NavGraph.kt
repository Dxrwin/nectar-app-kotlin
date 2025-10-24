package co.danydev.nectar.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import co.danydev.nectar.features.auth.LoginScreen
import co.danydev.nectar.features.auth.SignUpScreen
import co.danydev.nectar.features.onboarding.OnboardingScreen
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
    // Aquí agregarás más rutas cuando tengas el Home, etc.
    const val HOME = "home"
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
                    // Aquí navegarías al Home cuando lo crees
                    // Por ahora solo mostramos un mensaje
                    // navController.navigate(Routes.HOME) {
                    //     popUpTo(Routes.LOGIN) { inclusive = true }
                    // }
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
                    // Aquí navegarías al Home después de registrarse
                    // Por ahora volvemos a Login
                    navController.popBackStack()
                }
            )
        }

        // Aquí agregarás más pantallas (Home, Product Detail, Cart, etc.)
    }
}

