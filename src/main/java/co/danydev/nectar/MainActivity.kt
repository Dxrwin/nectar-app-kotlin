package co.danydev.nectar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import co.danydev.nectar.navigation.NectarNavGraph
import co.danydev.nectar.ui.theme.BackgroundWhite
import co.danydev.nectar.ui.theme.NectarTheme

/**
 * MainActivity
 * Punto de entrada de la aplicación
 * Configura el tema y el sistema de navegación
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // enableEdgeToEdge()
        setContent {
            NectarTheme {
                // Crear el controlador de navegación
                val navController = rememberNavController()
                
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = BackgroundWhite
                ) {
                    // Grafo de navegación - conecta todas las pantallas
                    NectarNavGraph(navController = navController)
                }
            }
        }
    }
}