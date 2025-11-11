# 📱 Componentes Reutilizables de Nectar

Este documento describe todos los componentes reutilizables creados para la pantalla de Shop/Home y cómo utilizarlos en tu proyecto.

## 🎨 Componentes UI

### 1. SearchBar
Barra de búsqueda con ícono y estilo personalizado.

**Ubicación:** `ui/components/SearchBar.kt`

**Uso:**
```kotlin
var searchQuery by remember { mutableStateOf("") }

SearchBar(
    value = searchQuery,
    onValueChange = { searchQuery = it },
    placeholder = "Search Store"
)
```

**Parámetros:**
- `value`: String - Texto actual del campo de búsqueda
- `onValueChange`: (String) -> Unit - Callback cuando cambia el texto
- `placeholder`: String - Texto de placeholder (por defecto: "Search Store")
- `modifier`: Modifier - Modificador opcional

---

### 2. SectionHeader
Encabezado de sección con título y botón "See all".

**Ubicación:** `ui/components/SectionHeader.kt`

**Uso:**
```kotlin
SectionHeader(
    title = "Exclusive Offer",
    onSeeAllClick = { /* Navegar a ver todos */ }
)
```

**Parámetros:**
- `title`: String - Título de la sección
- `onSeeAllClick`: () -> Unit - Callback cuando se presiona "See all"
- `modifier`: Modifier - Modificador opcional

---

### 3. ProductCard
Tarjeta de producto con imagen, nombre, cantidad, precio y botón de agregar.

**Ubicación:** `ui/components/ProductCard.kt`

**Uso:**
```kotlin
ProductCard(
    imageRes = R.drawable.logo_white,
    name = "Organic Bananas",
    quantity = "7pcs, Priceg",
    price = "$4.99",
    onAddClick = { /* Agregar al carrito */ },
    onProductClick = { /* Navegar a detalle */ }
)
```

**Parámetros:**
- `imageRes`: Int - Resource ID de la imagen del producto
- `name`: String - Nombre del producto
- `quantity`: String - Cantidad/peso del producto
- `price`: String - Precio formateado
- `onAddClick`: () -> Unit - Callback cuando se presiona el botón +
- `onProductClick`: () -> Unit - Callback cuando se presiona la tarjeta
- `modifier`: Modifier - Modificador opcional

**Dimensiones:** 173dp de ancho

---

### 4. CategoryCard
Tarjeta de categoría con imagen, título y color de fondo personalizado.

**Ubicación:** `ui/components/CategoryCard.kt`

**Uso:**
```kotlin
CategoryCard(
    imageRes = R.drawable.logo_white,
    title = "Pulses",
    backgroundColor = Color(0xFFF8A44C),
    onClick = { /* Navegar a categoría */ }
)
```

**Parámetros:**
- `imageRes`: Int - Resource ID de la imagen de la categoría
- `title`: String - Nombre de la categoría
- `backgroundColor`: Color - Color de fondo de la tarjeta
- `onClick`: () -> Unit - Callback cuando se presiona la tarjeta
- `modifier`: Modifier - Modificador opcional

---

### 5. BannerCarousel
Carrusel de banners con indicadores de página.

**Ubicación:** `ui/components/BannerCarousel.kt`

**Uso:**
```kotlin
val banners = listOf(
    BannerData(
        imageRes = R.drawable.bg_onbording,
        title = "Fresh Vegetables",
        subtitle = "Get Up To 40% OFF"
    )
)

BannerCarousel(banners = banners)
```

**Data Class:**
```kotlin
data class BannerData(
    val imageRes: Int,
    val title: String,
    val subtitle: String
)
```

**Parámetros:**
- `banners`: List<BannerData> - Lista de banners a mostrar
- `modifier`: Modifier - Modificador opcional

**Dimensiones:** 115dp de altura

---

### 6. BottomNavBar
Barra de navegación inferior con 5 items.

**Ubicación:** `ui/components/BottomNavBar.kt`

**Uso:**
```kotlin
var selectedItem by remember { mutableIntStateOf(0) }

BottomNavBar(
    selectedItem = selectedItem,
    onItemSelected = { index ->
        selectedItem = index
        // Manejar navegación según el index
    }
)
```

**Parámetros:**
- `selectedItem`: Int - Índice del item seleccionado (0-4)
- `onItemSelected`: (Int) -> Unit - Callback cuando se selecciona un item
- `modifier`: Modifier - Modificador opcional

**Items:**
0. Shop (Home)
1. Explore
2. Cart
3. Favourite
4. Account

---

## 🏠 Pantalla Principal

### HomeScreen
Pantalla principal de la tienda que integra todos los componentes.

**Ubicación:** `features/home/HomeScreen.kt`

**Uso:**
```kotlin
HomeScreen(
    onNavigateToExplore = { /* Navegar a Explore */ },
    onNavigateToCart = { /* Navegar a Cart */ },
    onNavigateToFavourite = { /* Navegar a Favourite */ },
    onNavigateToAccount = { /* Navegar a Account */ }
)
```

**Estructura:**
1. Header con logo y ubicación
2. Barra de búsqueda
3. Carrusel de banners
4. Sección "Exclusive Offer" con productos
5. Sección "Best Selling" con productos
6. Sección "Groceries" con categorías y productos
7. Bottom Navigation Bar

---

## 📦 Modelos de Datos

### Product
**Ubicación:** `data/models/Product.kt`

```kotlin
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
)
```

### Category
**Ubicación:** `data/models/Category.kt`

```kotlin
data class Category(
    val id: Int,
    val name: String,
    val imageRes: Int,
    val backgroundColor: Color,
    val borderColor: Color? = null
)
```

---

## 🎨 Colores Disponibles

Los colores están definidos en `ui/theme/Color.kt`:

```kotlin
val NectarGreen = Color(0xFF53B175)
val NectarGreenDark = Color(0xFF3D8B5C)
val NectarGreenLight = Color(0xFF6FD897)
val BackgroundWhite = Color(0xFFFFFFFF)
val BackgroundGray = Color(0xFFF2F3F2)
val TextPrimary = Color(0xFF181725)
val TextSecondary = Color(0xFF7C7C7C)
val TextPlaceholder = Color(0xFFB3B3B3)
val ErrorRed = Color(0xFFF44336)
```

---

## 🚀 Navegación

La navegación está configurada en `navigation/NavGraph.kt`:

**Rutas disponibles:**
- `Routes.SPLASH` - Pantalla de splash
- `Routes.ONBOARDING` - Pantalla de onboarding
- `Routes.LOGIN` - Pantalla de login
- `Routes.SIGN_UP` - Pantalla de registro
- `Routes.HOME` - Pantalla principal de tienda (Home)
- `Routes.EXPLORE` - Pantalla de exploración (pendiente)
- `Routes.CART` - Pantalla de carrito (pendiente)
- `Routes.FAVOURITE` - Pantalla de favoritos (pendiente)
- `Routes.ACCOUNT` - Pantalla de cuenta (pendiente)

---

## 📝 Notas de Implementación

1. **Imágenes**: Los productos usan iconos PNG. Todos los iconos siguen la convención de nomenclatura `ic_nombre.png`.

2. **Datos**: Los productos y categorías están hardcodeados en `HomeScreen`. En producción, estos datos deberían venir de:
   - Un ViewModel
   - Una API REST
   - Una base de datos local (Room)

3. **Estado**: Considera usar StateFlow/LiveData en un ViewModel para manejar el estado de la pantalla.

4. **LazyRow**: Se usa `LazyRow` para las listas horizontales de productos, que es eficiente para listas grandes.

5. **Navigation**: El bottom navigation bar actualmente solo maneja la navegación básica. Las pantallas Explore, Cart, Favourite y Account están pendientes de implementación.

6. **Iconos**: Todos los iconos PNG están en `res/drawable/` y usan el prefijo `ic_` siguiendo las convenciones de Android.

---

## 🔧 Próximos Pasos

1. **Implementar pantallas faltantes:**
   - ExploreScreen
   - CartScreen
   - FavouriteScreen
   - AccountScreen

2. **Agregar funcionalidad:**
   - Búsqueda real de productos
   - Agregar productos al carrito
   - Sistema de favoritos
   - Detalle de producto

3. **Integración con backend:**
   - Configurar Retrofit/Ktor para APIs
   - Implementar Room para cache local
   - Agregar manejo de estados de carga/error

4. **Mejoras UX:**
   - Animaciones de transición
   - Skeleton loaders
   - Pull to refresh
   - Manejo de estados vacíos

---

## 📱 Capturas

La pantalla implementada replica el diseño mostrado en la imagen de referencia con:
- ✅ Header con ubicación
- ✅ Barra de búsqueda
- ✅ Carrusel de banners
- ✅ Secciones de productos
- ✅ Tarjetas de categorías
- ✅ Bottom navigation bar

---

¿Tienes preguntas? Revisa el código fuente de cada componente, está bien documentado con comentarios. 🚀

