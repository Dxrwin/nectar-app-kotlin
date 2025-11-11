package co.danydev.nectar.data.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Modelo de datos para un Producto
 * Representa un producto en la app de Nectar
 */
@Parcelize
data class Product(
    val id: Int,
    val name: String,
    val description: String = "",
    val quantity: String,
    val price: String,
    val imageRes: Int,
    val category: String = "",
    val rating: Float = 0f,
    val reviews: Int = 0,
    val isFavorite: Boolean = false
) : Parcelable

