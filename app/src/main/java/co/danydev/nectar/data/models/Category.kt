package co.danydev.nectar.data.models

import androidx.compose.ui.graphics.Color

/**
 * Modelo de datos para una Categoría
 * Representa una categoría de productos
 */
data class Category(
    val id: Int,
    val name: String,
    val imageRes: Int,
    val backgroundColor: Color,
    val borderColor: Color? = null
)

