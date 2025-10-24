# 🚀 Guía Rápida - Nectar App

## ✅ ¿Qué se creó?

### 1. **Sistema de Navegación** ✨
- ✅ Splash Screen (pantalla de carga)
- ✅ Onboarding Screen (bienvenida)
- ✅ Login Screen (iniciar sesión)
- ✅ Sign Up Screen (registrarse)
- ✅ Navegación automática entre pantallas

### 2. **Componentes Reutilizables** 🧩
- ✅ `NectarButton` - Botón verde personalizado
- ✅ `NectarTextField` - Campo de texto con label

### 3. **Tema Personalizado** 🎨
- ✅ Colores de Nectar (verde #53B175)
- ✅ Colores de texto y fondo
- ✅ Tema consistente en toda la app

---

## 🎯 ¿Cómo ejecutar la app?

1. **Sincronizar Gradle:**
   ```bash
   # En Android Studio:
   File → Sync Project with Gradle Files
   ```

2. **Ejecutar en emulador o dispositivo:**
   ```bash
   # Click en el botón ▶️ Run en Android Studio
   # O presiona Shift + F10
   ```

3. **Ver el resultado:**
   - Verás el Splash Screen (2 segundos)
   - Luego Onboarding
   - Puedes navegar entre Login y Sign Up

---

## 📖 ¿Cómo agregar una nueva pantalla?

### Paso 1: Crear el archivo de la pantalla
```kotlin
// En: features/mipantalla/MiPantallaScreen.kt

package co.danydev.nectar.features.mipantalla

import androidx.compose.runtime.Composable

@Composable
fun MiPantallaScreen(
    onNavegar: () -> Unit
) {
    // Tu UI aquí
}
```

### Paso 2: Agregar la ruta en NavGraph.kt
```kotlin
// En Routes object:
const val MI_PANTALLA = "mi_pantalla"

// En NectarNavGraph:
composable(Routes.MI_PANTALLA) {
    MiPantallaScreen(
        onNavegar = { navController.navigate(Routes.OTRA_RUTA) }
    )
}
```

### Paso 3: Navegar desde otra pantalla
```kotlin
// En cualquier pantalla:
NectarButton(
    text = "Ir a Mi Pantalla",
    onClick = { navController.navigate(Routes.MI_PANTALLA) }
)
```

---

## 🎨 ¿Cómo cambiar colores?

Edita: `ui/theme/Color.kt`

```kotlin
// Cambia estos valores:
val NectarGreen = Color(0xFF53B175)  // Tu color aquí
val TextPrimary = Color(0xFF181725)
```

---

## 🖼️ ¿Cómo agregar imágenes?

### Paso 1: Agregar imagen a drawable
1. Copia tu imagen a: `app/src/main/res/drawable/`
2. Nombre: `mi_imagen.png` (sin espacios, minúsculas)

### Paso 2: Usar la imagen en código
```kotlin
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import co.danydev.nectar.R

Image(
    painter = painterResource(R.drawable.mi_imagen),
    contentDescription = "Descripción",
    modifier = Modifier.size(100.dp)
)
```

---

## 🔧 ¿Cómo usar los componentes?

### NectarButton
```kotlin
NectarButton(
    text = "Mi Botón",
    onClick = { /* Acción */ },
    enabled = true  // opcional
)
```

### NectarTextField
```kotlin
var texto by remember { mutableStateOf("") }

NectarTextField(
    label = "Email",
    value = texto,
    onValueChange = { texto = it },
    placeholder = "correo@ejemplo.com",
    keyboardType = KeyboardType.Email,
    isPassword = false  // true para password
)
```

---

## 🐛 ¿Errores comunes?

### 1. **Error: "Unresolved reference: R"**
**Solución:** Sync Gradle (File → Sync Project with Gradle Files)

### 2. **Error: "NavController not found"**
**Solución:** Asegúrate de pasar el navController como parámetro

### 3. **App no compila después de agregar imagen**
**Solución:** Clean & Rebuild (Build → Clean Project → Rebuild Project)

---

## 📝 To-Do: Próximas mejoras

- [ ] Agregar imágenes reales (reemplazar emojis 🥕 🚚)
- [ ] Crear pantalla Home
- [ ] Agregar validación de formularios
- [ ] Conectar con backend/Firebase
- [ ] Agregar pantalla de productos
- [ ] Agregar carrito de compras

---

## 🆘 ¿Necesitas ayuda?

1. **Lee los comentarios** en el código
2. **Revisa** `ESTRUCTURA_PROYECTO.md` para entender la organización
3. **Experimenta:** No tengas miedo de cambiar cosas y ver qué pasa
4. **Usa Git:** Haz commits frecuentes para poder volver atrás

---

## 📱 Estructura Visual

```
┌─────────────────────────────┐
│     SplashScreen (2s)       │  🟢 Verde con logo
│         🥕 nectar           │
└─────────────────────────────┘
              ↓
┌─────────────────────────────┐
│    OnboardingScreen         │  Imagen + Welcome
│      [Get Started]          │
└─────────────────────────────┘
              ↓
┌─────────────────────────────┐
│      LoginScreen            │  📧 Email
│  Email: ________________    │  🔒 Password
│  Password: ____________     │  [Log In]
│      [Log In]               │  → SignUp
│  Don't have account? SignUp │
└─────────────────────────────┘
              ↕
┌─────────────────────────────┐
│      SignUpScreen           │  👤 Username
│  Username: _____________    │  📧 Email
│  Email: ________________    │  🔒 Password
│  Password: ____________     │  [Sign Up]
│      [Sign Up]              │  → Login
│  Already have account?      │
└─────────────────────────────┘
```

---

¡Listo para codificar! 💪✨

