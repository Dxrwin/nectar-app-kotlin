# 🔐 Configuración de API y Autenticación

Este documento explica cómo configurar y usar el sistema de autenticación en la app Nectar.

## 📋 Estructura Implementada

```
app/
├── data/
│   ├── local/
│   │   └── TokenManager.kt          # Manejo de tokens con DataStore
│   ├── models/
│   │   └── AuthModels.kt            # Modelos de datos (LoginRequest, LoginResponse, etc.)
│   ├── remote/
│   │   ├── ApiService.kt            # Interfaz de Retrofit
│   │   └── RetrofitClient.kt        # Cliente Retrofit singleton
│   └── repository/
│       └── AuthRepository.kt        # Repositorio de autenticación
└── features/
    └── auth/
        ├── AuthViewModel.kt         # ViewModel para manejar estados
        └── LoginScreen.kt           # UI actualizada con API
```

## 🚀 Configuración Inicial

### 1. Configurar la URL de tu API

Edita el archivo `RetrofitClient.kt`:

```kotlin
private const val BASE_URL = "http://10.0.2.2:8000/" // Para emulador
// o
private const val BASE_URL = "http://TU_IP:8000/" // Para dispositivo físico
```

**URLs especiales:**
- `10.0.2.2` - Para emulador Android (apunta a localhost de tu PC)
- `localhost` - NO funciona en emulador, solo en dispositivo físico
- `192.168.x.x` - Tu IP local para dispositivos físicos en la misma red

### 2. Verificar que tu API esté corriendo

Asegúrate de que tu backend esté ejecutándose en:
```bash
http://localhost:8000
```

### 3. Probar los endpoints

Usa Postman o curl para verificar:

```bash
# Login
curl -X POST http://localhost:8000/auth/login \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "username=admin&password=admin123"
```

## 📱 Cómo Funciona

### Flujo de Autenticación

1. **Usuario ingresa credenciales** en `LoginScreen`
2. `AuthViewModel` valida los datos
3. `AuthRepository` hace la petición HTTP a la API
4. Si es exitoso:
   - Se guarda el token en `DataStore` (persistente)
   - Se navega a `HomeScreen`
5. Si falla:
   - Se muestra un `Snackbar` con el error

### Componentes Principales

#### 1. ApiService (Retrofit)
Define los endpoints de la API:

```kotlin
@FormUrlEncoded
@POST("auth/login")
suspend fun login(
    @Field("username") username: String,
    @Field("password") password: String
): Response<LoginResponse>
```

#### 2. TokenManager (DataStore)
Guarda y recupera el token de forma persistente:

```kotlin
suspend fun saveToken(token: String, username: String)
suspend fun clearToken()
val token: Flow<String?>
```

#### 3. AuthRepository
Maneja la lógica de negocio:

```kotlin
suspend fun login(username: String, password: String): Result<LoginResponse>
suspend fun isLoggedIn(): Boolean
suspend fun logout()
```

#### 4. AuthViewModel
Maneja estados de UI:

```kotlin
sealed class AuthUiState {
    object Idle : AuthUiState()
    object Loading : AuthUiState()
    data class Success(val message: String) : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}
```

## 🔧 Uso en Código

### Hacer Login

```kotlin
val viewModel = AuthViewModel(authRepository)
viewModel.login("admin", "admin123")

// Observar estado
val uiState by viewModel.uiState.collectAsState()
when (uiState) {
    is AuthUiState.Loading -> { /* Mostrar loading */ }
    is AuthUiState.Success -> { /* Navegar a home */ }
    is AuthUiState.Error -> { /* Mostrar error */ }
    else -> { /* Idle */ }
}
```

### Verificar si está logueado

```kotlin
val isLoggedIn = authRepository.isLoggedIn()
if (isLoggedIn) {
    // Usuario ya tiene sesión
}
```

### Logout

```kotlin
authRepository.logout() // Borra el token
```

### Obtener perfil

```kotlin
val result = authRepository.getProfile()
if (result.isSuccess) {
    val profile = result.getOrNull()
    println("Usuario: ${profile?.username}")
}
```

## 📦 Dependencias Agregadas

```kotlin
// Retrofit para API
implementation("com.squareup.retrofit2:retrofit:2.9.0")
implementation("com.squareup.retrofit2:converter-gson:2.9.0")
implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")

// ViewModel
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")

// DataStore para guardar token
implementation("androidx.datastore:datastore-preferences:1.0.0")
```

## 🔑 Credenciales de Prueba

Según tu colección de Postman:

```
Username: admin
Password: admin123
```

## 🐛 Troubleshooting

### Error: "Unable to resolve host"
- Verifica que tu API esté corriendo
- Para emulador, usa `10.0.2.2` en lugar de `localhost`
- Verifica los permisos en `AndroidManifest.xml`

### Error: "Cleartext HTTP traffic not permitted"
Si usas HTTP (no HTTPS), agrega en `AndroidManifest.xml`:

```xml
<application
    android:usesCleartextTraffic="true"
    ...>
```

### Token no se guarda
- Verifica que DataStore esté funcionando
- Los logs mostrarán si hay errores al guardar

### API responde pero login falla
- Verifica el formato de la respuesta JSON
- Revisa los logs de Retrofit (LoggingInterceptor está activo)

## 📝 Próximos Pasos

1. ✅ Login funcional
2. ⏳ Implementar registro (SignUpScreen)
3. ⏳ Auto-login si hay token guardado
4. ⏳ Refresh token
5. ⏳ Manejo de sesión expirada

## 🔒 Seguridad

**Nota importante:** 
- Los tokens se guardan en DataStore (encriptado por el sistema)
- Para producción, considera usar EncryptedSharedPreferences
- Nunca guardes contraseñas en texto plano
- Usa HTTPS en producción

---

¿Tienes problemas? Revisa los logs de Android Studio con el filtro "Retrofit" o "Auth" para ver las peticiones HTTP.

