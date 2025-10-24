# 🥕 Nectar - Online Groceriet

Aplicación móvil de comercio de alimentos desarrollada con **Jetpack Compose** y **Kotlin**.

![Status](https://img.shields.io/badge/status-en%20desarrollo-yellow)
![Kotlin](https://img.shields.io/badge/kotlin-2.0.21-blue)
![Compose](https://img.shields.io/badge/compose-latest-green)

---

## 📱 Pantallas Implementadas

- ✅ **Splash Screen** - Pantalla de carga inicial
- ✅ **Onboarding** - Pantalla de bienvenida
- ✅ **Login** - Inicio de sesión
- ✅ **Sign Up** - Registro de usuario
- 🚧 **Home** - Próximamente
- 🚧 **Productos** - Próximamente
- 🚧 **Carrito** - Próximamente

---

## 🗂️ Estructura del Proyecto

```
nectar/
│
├── 📱 MainActivity.kt                    # Punto de entrada
│
├── 🧭 navigation/
│   └── NavGraph.kt                      # Sistema de navegación
│
├── 🎨 ui/
│   ├── theme/                           # Colores y tema
│   └── components/                      # Componentes reutilizables
│       ├── NectarButton.kt
│       └── NectarTextField.kt
│
└── 📄 features/                         # Pantallas
    ├── splash/                          # Pantalla de carga
    ├── onboarding/                      # Bienvenida
    └── auth/                            # Login y SignUp
```

> **💡 Tip:** Cada feature (funcionalidad) tiene su propia carpeta. Esto hace el código más organizado y fácil de entender.

---

## 🎨 Tema y Colores

**Colores principales:**
- 🟢 Verde Nectar: `#53B175`
- ⚫ Texto Principal: `#181725`
- 🔘 Texto Secundario: `#7C7C7C`

**Tipografía:**
- Títulos: SemiBold, 26sp
- Cuerpo: Normal, 16sp
- Botones: SemiBold, 18sp

---

## 🚀 Cómo Ejecutar

### Requisitos
- Android Studio Hedgehog o superior
- JDK 11
- Android SDK 26+ (Android 8.0+)

### Pasos

1. **Clonar o abrir el proyecto:**
   ```bash
   cd nectar
   ```

2. **Sincronizar Gradle:**
   - En Android Studio: `File` → `Sync Project with Gradle Files`
   - O espera a que se sincronice automáticamente

3. **Ejecutar:**
   - Click en ▶️ **Run** en Android Studio
   - O presiona `Shift + F10`

4. **Ver en emulador/dispositivo:**
   - La app iniciará con el Splash Screen
   - Navega a través de las pantallas

---

## 📚 Documentación

- 📖 **[ESTRUCTURA_PROYECTO.md](ESTRUCTURA_PROYECTO.md)** - Explicación detallada de la arquitectura
- 🚀 **[GUIA_RAPIDA.md](GUIA_RAPIDA.md)** - Guía rápida para empezar
- 💻 **[EJEMPLOS_CODIGO.md](EJEMPLOS_CODIGO.md)** - Ejemplos de código para copiar y pegar

---

## 🛠️ Tecnologías Utilizadas

| Tecnología | Uso |
|------------|-----|
| **Kotlin** | Lenguaje principal |
| **Jetpack Compose** | UI moderna y declarativa |
| **Navigation Compose** | Navegación entre pantallas |
| **Material Design 3** | Componentes de UI |

---

## 🎯 Patrón de Diseño

Este proyecto usa una **arquitectura por features** (funcionalidades):

- ✅ **Fácil de entender** - Cada pantalla en su carpeta
- ✅ **Organizado** - Código agrupado por funcionalidad
- ✅ **Escalable** - Fácil agregar nuevas features
- ✅ **Mantenible** - Código limpio y bien documentado

### ¿Por qué features?

```
❌ MAL - Todo mezclado:
screens/
  - SplashScreen.kt
  - OnboardingScreen.kt
  - LoginScreen.kt
  - SignUpScreen.kt
  - HomeScreen.kt
  - ProductScreen.kt
  (difícil encontrar cosas relacionadas)

✅ BIEN - Organizado por features:
features/
  - splash/
  - onboarding/
  - auth/
    - LoginScreen.kt
    - SignUpScreen.kt
  - home/
  - products/
  (todo relacionado junto)
```

---

## 🔄 Flujo de la App

```
      🟢 Splash (2s)
           ↓
      👋 Onboarding
           ↓
      🔐 Login ⇄ 📝 Sign Up
           ↓
      🏠 Home (próximamente)
```

---

## 🧩 Componentes Reutilizables

### NectarButton
Botón verde redondeado usado en toda la app.

```kotlin
NectarButton(
    text = "Continuar",
    onClick = { /* acción */ }
)
```

### NectarTextField
Campo de texto con label y estilos consistentes.

```kotlin
NectarTextField(
    label = "Email",
    value = email,
    onValueChange = { email = it },
    keyboardType = KeyboardType.Email
)
```

---

## 📝 Próximas Mejoras

- [ ] Agregar imágenes reales (logos, backgrounds)
- [ ] Crear pantalla Home con productos
- [ ] Implementar validación de formularios
- [ ] Agregar autenticación con Firebase/Backend
- [ ] Crear pantalla de productos y detalle
- [ ] Implementar carrito de compras
- [ ] Agregar perfil de usuario

---

## 🆘 ¿Necesitas Ayuda?

1. **Lee la documentación** en los archivos `.md`
2. **Revisa los ejemplos** en `EJEMPLOS_CODIGO.md`
3. **Experimenta** - El código está bien comentado
4. **Busca en los comentarios** - Cada archivo explica qué hace

---

## 👨‍💻 Desarrollo

**Convenciones de código:**
- Archivos: `PascalCase.kt`
- Funciones Composable: `PascalCase`
- Variables: `camelCase`
- Constantes: `SCREAMING_SNAKE_CASE`

**Estructura de commits:**
```bash
feat: Nueva pantalla de productos
fix: Corrige error en navegación
docs: Actualiza README
style: Mejora UI de login
```

---

## 📄 Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.

---

## 🎉 ¡Gracias!

Desarrollado con ❤️ usando Jetpack Compose

**¿Preguntas o sugerencias?**
- Lee la documentación en los archivos `.md`
- Revisa los comentarios en el código
- Experimenta y aprende

---

**Happy Coding!** 🚀✨

