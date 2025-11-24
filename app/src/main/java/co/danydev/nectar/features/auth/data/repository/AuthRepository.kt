package co.danydev.nectar.features.auth.data.repository

import android.util.Log
import co.danydev.nectar.data.local.TokenManager
import co.danydev.nectar.features.auth.data.models.LoginResponse
import co.danydev.nectar.features.auth.data.models.UserProfile
import co.danydev.nectar.features.auth.data.remote.AuthApiService

/**
 * Repositorio de autenticación
 * Maneja la lógica de negocio relacionada con auth
 */
class AuthRepository(
    private val apiService: AuthApiService,
    private val tokenManager: TokenManager
) {
    
    /**
     * Realiza el login del usuario
     * @return Result con LoginResponse o mensaje de error
     */
    suspend fun login(username: String, password: String): Result<LoginResponse> {
        return try {
            val response = apiService.login(username, password)
            
            if (response.isSuccessful && response.body() != null) {
                val loginResponse = response.body()!!
                // Guardar token
                tokenManager.saveToken(loginResponse.accessToken)
                Result.success(loginResponse)
            } else {
                val errorBody = response.errorBody()?.string()

                val errorMessage = when (response.code()) {
                    401 -> "Credenciales incorrectas"
                    404 -> "Usuario no encontrado"
                    500 -> "Error del servidor"
                    else -> "Error al iniciar sesión: ${response.code()}"
                }
                Result.failure(Exception(errorMessage))
            }
        } catch (e: Exception) {
            Log.e("AuthRepository", "Excepción en login", e)
            Result.failure(Exception("Error de conexión: ${e.message}"))
        }
    }
    
    /**
     * Obtiene el perfil del usuario actual
     */
    suspend fun getUserProfile(): Result<UserProfile> {
        return try {
            val token = tokenManager.getToken() ?: return Result.failure(Exception("No hay sesión activa"))
            val response = apiService.getUserProfile("Bearer $token")
            
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Error al obtener perfil"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Error de conexión: ${e.message}"))
        }
    }
    
    /**
     * Cierra la sesión del usuario
     */
    suspend fun logout() {
        tokenManager.clearToken()
    }
}

