package co.danydev.nectar.features.explore.data.models

import androidx.compose.ui.graphics.Color

/**
 * Modelo de datos para una Categoría en la pantalla Explore
 */
data class ExploreCategory(
    val id: Int,
    val name: String,
    val imageRes: Int,
    val backgroundColor: Color,
    val borderColor: Color
)

