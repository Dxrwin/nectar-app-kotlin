package co.danydev.nectar.features.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import co.danydev.nectar.R
import co.danydev.nectar.ui.theme.NectarGreen
import kotlinx.coroutines.delay

/**
 * Pantalla de Splash (Carga inicial)
 * Se muestra al iniciar la app durante 2 segundos
 * 
 * @param onNavigateToOnboarding: Callback que se ejecuta después de 2 segundos
 */
@Composable
fun SplashScreen(
    onNavigateToOnboarding: () -> Unit
) {
    // Efecto que navega automáticamente después de 2 segundos
    LaunchedEffect(Unit) {
        delay(2000) // 2 segundos
        onNavigateToOnboarding()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NectarGreen),
        contentAlignment = Alignment.Center
    ) {
        // Logo del splash screen
        Image(
            painter = painterResource(R.drawable.logo_splash_screen),
            contentDescription = "Nectar Logo",
            modifier = Modifier.size(200.dp),
            contentScale = ContentScale.Fit
        )
    }
}

