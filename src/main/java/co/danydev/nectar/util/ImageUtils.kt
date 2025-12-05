package co.danydev.nectar.util

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import co.danydev.nectar.R

object ImageUtils {

    /**
     * Busca el ID de un recurso drawable por su nombre (String).
     * Si no lo encuentra, devuelve una imagen por defecto.
     */
    @Composable
    fun getDrawableIdByName(imageName: String?): Int {
        if (imageName.isNullOrEmpty()) return R.drawable.logo_splash_screen // Imagen por defecto

        val context = LocalContext.current

        // La magia ocurre aquí: getIdentifier busca el ID basado en el nombre
        val resourceId = context.resources.getIdentifier(
            imageName,
            "drawable",
            context.packageName
        )

        // Si resourceId es 0, significa que no encontró la imagen
        return if (resourceId != 0) resourceId else R.drawable.logo_splash_screen
    }
}