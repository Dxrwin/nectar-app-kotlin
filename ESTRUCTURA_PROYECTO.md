# 📱 Estructura del Proyecto Nectar

## 🗂️ Organización de Carpetas

```
app/src/main/java/co/danydev/nectar/
│
├── 📱 MainActivity.kt              # Punto de entrada de la app
│
├── 🧭 navigation/                  # Sistema de navegación
│   └── NavGraph.kt                 # Define las rutas y conexiones entre pantallas
│
├── 🎨 ui/                          # Elementos de interfaz
│   ├── theme/                      # Tema de la app
│   │   ├── Color.kt               # Colores de Nectar (verde, etc.)
│   │   ├── Theme.kt               # Configuración del tema
│   │   └── Type.kt                # Tipografía
│   │
│   └── components/                 # Componentes reutilizables
│       ├── NectarButton.kt        # Botón personalizado verde
│       └── NectarTextField.kt     # Campo de texto personalizado
│
└── 📄 features/                    # Pantallas organizadas por funcionalidad
    │
    ├── splash/                     # Pantalla de carga
    │   └── SplashScreen.kt
    │
    ├── onboarding/                 # Pantalla de bienvenida
    │   └── OnboardingScreen.kt
    │
    └── auth/                       # Pantallas de autenticación
        ├── LoginScreen.kt          # Iniciar sesión
        └── SignUpScreen.kt         # Registrarse
```

---

## 🎯 ¿Cómo funciona?

### 1️⃣ **MainActivity.kt**
- Es el punto de entrada de la app
- Configura el tema de Nectar (colores verdes)
- Inicializa el sistema de navegación

### 2️⃣ **Navegación (navigation/NavGraph.kt)**
- Define todas las rutas: `SPLASH`, `ONBOARDING`, `LOGIN`, `SIGN_UP`
- Conecta las pantallas entre sí
- Maneja el flujo: Splash → Onboarding → Login ⇄ SignUp

### 3️⃣ **Componentes Reutilizables (ui/components/)**

#### `NectarButton.kt`
- Botón verde redondeado usado en toda la app
- Parámetros:
  - `text`: Texto del botón
  - `onClick`: Qué hacer cuando se presiona
  - `enabled`: Si está habilitado o no

#### `NectarTextField.kt`
- Campo de texto con label y estilos de Nectar
- Parámetros:
  - `label`: "Email", "Password", etc.
  - `value`: Valor actual del campo
  - `onValueChange`: Qué hacer cuando cambia
  - `isPassword`: Si es campo de contraseña (oculta texto)

### 4️⃣ **Pantallas (features/)**

#### **SplashScreen** (splash/)
- Se muestra 2 segundos al abrir la app
- Luego navega automáticamente a Onboarding
- Muestra el logo de Nectar

#### **OnboardingScreen** (onboarding/)
- Pantalla de bienvenida
- Muestra "Welcome to our store"
- Botón "Get Started" → va a Login

#### **LoginScreen** (auth/)
- Formulario de inicio de sesión
- Campos: Email y Password
- Botón "Log In"
- Link "Don't have an account? Signup"

#### **SignUpScreen** (auth/)
- Formulario de registro
- Campos: Username, Email y Password
- Botón "Sign Up"
- Términos y condiciones
- Link "Already have an account? Singup"

---

## 🎨 Colores (ui/theme/Color.kt)

```kotlin
NectarGreen = #53B175        // Verde principal
NectarGreenDark = #3D8B5C    // Verde oscuro
NectarGreenLight = #6FD897   // Verde claro

TextPrimary = #181725        // Texto principal (negro)
TextSecondary = #7C7C7C      // Texto secundario (gris)
TextPlaceholder = #B3B3B3    // Placeholder (gris claro)

BackgroundWhite = #FFFFFF    // Fondo blanco
BackgroundGray = #F2F3F2     // Fondo gris
```

---

## 🔄 Flujo de Navegación

```
📱 App inicia
    ↓
🟢 SplashScreen (2 segundos)
    ↓
👋 OnboardingScreen
    ↓ (click "Get Started")
🔐 LoginScreen
    ↕ (click "Signup" / "Login")
📝 SignUpScreen
    ↓ (después de login/registro)
🏠 [Aquí irá tu Home/Dashboard]
```

---

## 📝 Convenciones de Código

### **Nombres de archivos:**
- Pantallas: `NombrePantallaScreen.kt`
- Componentes: `NombreComponente.kt`
- Una carpeta por feature (función)

### **Comentarios:**
- Cada archivo tiene un comentario explicando qué hace
- Los parámetros están documentados
- Código en español para que sea más fácil de entender

### **Estructura de Composables:**
```kotlin
@Composable
fun MiPantalla(
    onNavegar: () -> Unit  // Callbacks para navegación
) {
    // Estados (recuerda usar remember)
    var texto by remember { mutableStateOf("") }
    
    // UI
    Column {
        // Contenido
    }
}
```

---

## 🚀 Próximos Pasos

1. **Agregar imágenes reales:**
   - Reemplaza los placeholders (🥕, 🚚) con tus imágenes
   - Pon las imágenes en `res/drawable/`
   - Usa `painterResource(R.drawable.tu_imagen)`

2. **Crear pantalla Home:**
   - Nueva carpeta: `features/home/`
   - Archivo: `HomeScreen.kt`
   - Agregar ruta en `NavGraph.kt`

3. **Agregar lógica de autenticación:**
   - Conectar con Firebase o tu backend
   - Validar campos (email válido, password fuerte)
   - Guardar sesión del usuario

4. **Más pantallas:**
   - Catálogo de productos
   - Detalle de producto
   - Carrito de compras
   - Perfil de usuario

---

## 💡 Consejos para Aprender

1. **Lee los comentarios** en cada archivo
2. **Experimenta**: Cambia colores, textos, tamaños
3. **Un paso a la vez**: No intentes entender todo de golpe
4. **Reutiliza componentes**: Usa `NectarButton` y `NectarTextField` en lugar de crear nuevos
5. **Sigue el patrón**: Cuando agregues pantallas nuevas, cópialas como base

---

## 📚 Recursos Útiles

- [Jetpack Compose Docs](https://developer.android.com/jetpack/compose)
- [Navigation Compose](https://developer.android.com/jetpack/compose/navigation)
- [Material Design 3](https://m3.material.io/)

---

¡Feliz codificación! 🎉

