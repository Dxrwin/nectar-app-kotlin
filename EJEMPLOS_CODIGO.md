# 💻 Ejemplos de Código - Nectar

## 📄 Template: Nueva Pantalla Completa

```kotlin
package co.danydev.nectar.features.nombre_feature

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.danydev.nectar.ui.components.NectarButton
import co.danydev.nectar.ui.components.NectarTextField
import co.danydev.nectar.ui.theme.*

/**
 * [Descripción de tu pantalla]
 * 
 * @param onNavigate: Callback para navegación
 */
@Composable
fun TuNuevaPantallaScreen(
    onNavigate: () -> Unit
) {
    // Estados
    var texto by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 25.dp)
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        // Título
        Text(
            text = "Tu Título",
            fontSize = 26.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Contenido aquí
        
        Spacer(modifier = Modifier.height(30.dp))

        // Botón
        NectarButton(
            text = "Continuar",
            onClick = onNavigate
        )
    }
}
```

---

## 🎨 Ejemplos de Layout

### Layout Centrado
```kotlin
Box(
    modifier = Modifier.fillMaxSize(),
    contentAlignment = Alignment.Center
) {
    Text("Contenido centrado")
}
```

### Layout Vertical (uno debajo del otro)
```kotlin
Column(
    modifier = Modifier
        .fillMaxSize()
        .padding(20.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center
) {
    Text("Elemento 1")
    Spacer(modifier = Modifier.height(16.dp))
    Text("Elemento 2")
}
```

### Layout Horizontal (uno al lado del otro)
```kotlin
Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
) {
    Text("Izquierda")
    Text("Derecha")
}
```

---

## 🔘 Ejemplos de Botones

### Botón Simple
```kotlin
NectarButton(
    text = "Continuar",
    onClick = { /* acción */ }
)
```

### Botón Deshabilitado
```kotlin
var isLoading by remember { mutableStateOf(false) }

NectarButton(
    text = if (isLoading) "Cargando..." else "Enviar",
    onClick = { 
        isLoading = true
        // Tu lógica aquí
    },
    enabled = !isLoading
)
```

### Botón con Color Personalizado
```kotlin
NectarButton(
    text = "Eliminar",
    onClick = { /* acción */ },
    backgroundColor = ErrorRed,
    textColor = BackgroundWhite
)
```

---

## ✏️ Ejemplos de Campos de Texto

### Campo de Email
```kotlin
var email by remember { mutableStateOf("") }

NectarTextField(
    label = "Email",
    value = email,
    onValueChange = { email = it },
    placeholder = "tu@email.com",
    keyboardType = KeyboardType.Email
)
```

### Campo de Password
```kotlin
var password by remember { mutableStateOf("") }

NectarTextField(
    label = "Contraseña",
    value = password,
    onValueChange = { password = it },
    placeholder = "••••••••",
    keyboardType = KeyboardType.Password,
    isPassword = true
)
```

### Campo de Número
```kotlin
var phone by remember { mutableStateOf("") }

NectarTextField(
    label = "Teléfono",
    value = phone,
    onValueChange = { phone = it },
    placeholder = "123456789",
    keyboardType = KeyboardType.Phone
)
```

---

## 🖼️ Ejemplos de Imágenes

### Imagen desde Resources
```kotlin
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource

Image(
    painter = painterResource(R.drawable.tu_imagen),
    contentDescription = "Descripción",
    modifier = Modifier.size(100.dp)
)
```

### Imagen Redondeada
```kotlin
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip

Image(
    painter = painterResource(R.drawable.tu_imagen),
    contentDescription = "Avatar",
    modifier = Modifier
        .size(80.dp)
        .clip(CircleShape)
)
```

### Imagen con Fondo
```kotlin
Box(
    modifier = Modifier
        .size(100.dp)
        .background(NectarGreen, shape = RoundedCornerShape(12.dp)),
    contentAlignment = Alignment.Center
) {
    Image(
        painter = painterResource(R.drawable.tu_imagen),
        contentDescription = "Icono"
    )
}
```

---

## 🧭 Ejemplos de Navegación

### Navegar a otra pantalla
```kotlin
NectarButton(
    text = "Ir al Home",
    onClick = { 
        navController.navigate(Routes.HOME)
    }
)
```

### Navegar y limpiar stack (no volver atrás)
```kotlin
navController.navigate(Routes.HOME) {
    popUpTo(Routes.LOGIN) { inclusive = true }
}
```

### Volver atrás
```kotlin
navController.popBackStack()
```

### Pasar datos entre pantallas
```kotlin
// En Routes:
const val PRODUCT_DETAIL = "product/{productId}"

// Navegar:
navController.navigate("product/123")

// En NavGraph:
composable(
    route = Routes.PRODUCT_DETAIL,
    arguments = listOf(navArgument("productId") { type = NavType.StringType })
) { backStackEntry ->
    val productId = backStackEntry.arguments?.getString("productId")
    ProductDetailScreen(productId = productId ?: "")
}
```

---

## 🎯 Ejemplos de Estados

### Estado Simple
```kotlin
var contador by remember { mutableStateOf(0) }

Text("Contador: $contador")
NectarButton(
    text = "Incrementar",
    onClick = { contador++ }
)
```

### Estado de Lista
```kotlin
var items by remember { mutableStateOf(listOf("Item 1", "Item 2")) }

Column {
    items.forEach { item ->
        Text(item)
    }
    
    NectarButton(
        text = "Agregar Item",
        onClick = { 
            items = items + "Item ${items.size + 1}"
        }
    )
}
```

### Estado de Carga (Loading)
```kotlin
var isLoading by remember { mutableStateOf(false) }

if (isLoading) {
    CircularProgressIndicator()
} else {
    NectarButton(
        text = "Cargar Datos",
        onClick = { 
            isLoading = true
            // Simular carga
            // isLoading = false cuando termine
        }
    )
}
```

---

## 📝 Ejemplos de Validación

### Validar Email
```kotlin
fun isValidEmail(email: String): Boolean {
    return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
}

// Uso:
var email by remember { mutableStateOf("") }
var emailError by remember { mutableStateOf("") }

NectarTextField(
    label = "Email",
    value = email,
    onValueChange = { 
        email = it
        emailError = if (!isValidEmail(it)) "Email inválido" else ""
    }
)

if (emailError.isNotEmpty()) {
    Text(emailError, color = ErrorRed, fontSize = 12.sp)
}
```

### Validar Password
```kotlin
fun isValidPassword(password: String): Boolean {
    return password.length >= 6
}

var password by remember { mutableStateOf("") }
var passwordError by remember { mutableStateOf("") }

NectarTextField(
    label = "Password",
    value = password,
    onValueChange = { 
        password = it
        passwordError = if (!isValidPassword(it)) {
            "Mínimo 6 caracteres"
        } else ""
    },
    isPassword = true
)
```

---

## 🎨 Ejemplos de Estilo

### Texto con Estilo
```kotlin
Text(
    text = "Título Grande",
    fontSize = 32.sp,
    fontWeight = FontWeight.Bold,
    color = TextPrimary
)

Text(
    text = "Subtítulo",
    fontSize = 16.sp,
    fontWeight = FontWeight.Normal,
    color = TextSecondary
)
```

### Tarjeta con Sombra
```kotlin
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults

Card(
    modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
    colors = CardDefaults.cardColors(
        containerColor = BackgroundWhite
    ),
    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Contenido de la tarjeta")
    }
}
```

### Divisor (línea separadora)
```kotlin
import androidx.compose.material3.Divider

Divider(
    modifier = Modifier.padding(vertical = 16.dp),
    color = BackgroundGray,
    thickness = 1.dp
)
```

---

## 🔄 Ejemplos de Listas

### Lista Simple
```kotlin
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

val productos = listOf("Manzana", "Naranja", "Plátano")

LazyColumn {
    items(productos) { producto ->
        Text(
            text = producto,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    }
}
```

### Lista con Click
```kotlin
LazyColumn {
    items(productos) { producto ->
        Text(
            text = producto,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { /* Acción al hacer click */ }
                .padding(16.dp)
        )
    }
}
```

---

## ⏱️ Ejemplos de Efectos

### Ejecutar algo al cargar la pantalla
```kotlin
LaunchedEffect(Unit) {
    // Se ejecuta una sola vez al cargar
    println("Pantalla cargada")
}
```

### Ejecutar algo después de un delay
```kotlin
import kotlinx.coroutines.delay

LaunchedEffect(Unit) {
    delay(2000) // 2 segundos
    // Acción después del delay
}
```

### Ejecutar algo cuando cambia un estado
```kotlin
var contador by remember { mutableStateOf(0) }

LaunchedEffect(contador) {
    // Se ejecuta cada vez que contador cambia
    println("Contador cambió a: $contador")
}
```

---

## 🎁 Consejos Extra

1. **Siempre usa `remember`** para estados
2. **Usa `Spacer`** para separar elementos
3. **Agrupa código** en Composables pequeños y reutilizables
4. **Comenta tu código** para recordar qué hace cada parte
5. **Experimenta** con los valores para ver qué pasa

---

¡Copia, pega y personaliza! 🚀

