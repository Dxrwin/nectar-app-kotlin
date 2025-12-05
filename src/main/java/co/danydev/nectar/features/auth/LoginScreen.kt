package co.danydev.nectar.features.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.danydev.nectar.data.local.TokenManager
import co.danydev.nectar.data.remote.RetrofitClient
import co.danydev.nectar.features.auth.data.repository.AuthRepository
import co.danydev.nectar.ui.components.NectarButton
import co.danydev.nectar.ui.components.NectarTextField
import co.danydev.nectar.ui.theme.BackgroundWhite
import co.danydev.nectar.ui.theme.NectarGreen
import co.danydev.nectar.ui.theme.TextPrimary
import co.danydev.nectar.ui.theme.TextSecondary
import kotlinx.coroutines.launch

/**
 * Pantalla de Login
 * Permite al usuario iniciar sesión con email y contraseña
 * 
 * @param onNavigateToSignUp: Callback para navegar a la pantalla de registro
 * @param onLoginSuccess: Callback que se ejecuta cuando el login es exitoso
 */
@Composable
fun LoginScreen(
    onNavigateToSignUp: () -> Unit,
    onLoginSuccess: () -> Unit
) {
    // Inicializar ViewModel
    val context = LocalContext.current
    val tokenManager = remember { TokenManager(context) }
    val authApiService = RetrofitClient.authApiService
    val authRepository = remember { AuthRepository(authApiService, tokenManager) }
    val viewModel = remember { AuthViewModel(authRepository) }
    
    // Estados
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }

    val scope = rememberCoroutineScope()
    
    // Observar cambios en el estado
    LaunchedEffect(uiState) {
        when (uiState) {
            is AuthUiState.Success -> {
                onLoginSuccess()
                viewModel.resetState()
            }
            is AuthUiState.Error -> {
                scope.launch {
                    snackbarHostState.showSnackbar((uiState as AuthUiState.Error).message)
                    viewModel.resetState()
                }
            }
            else -> {}
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundWhite)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 25.dp)
        ) {

        Spacer(modifier = Modifier.height(80.dp))

        // Logo
        Image(
            painter = painterResource(co.danydev.nectar.R.drawable.logo_full_color),
            contentDescription = "Nectar Logo",
            modifier = Modifier
                .size(60.dp)
                .align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(80.dp))

        // Título
        Text(
            text = "Loging",
            fontSize = 26.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Subtítulo
        Text(
            text = "Enter your emails and password",
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Campo Username/Email
        NectarTextField(
            label = "Username",
            value = username,
            onValueChange = { username = it },
            placeholder = "admin",
            keyboardType = KeyboardType.Text
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Campo Password
        NectarTextField(
            label = "Password",
            value = password,
            onValueChange = { password = it },
            placeholder = "••••••••",
            keyboardType = KeyboardType.Password,
            isPassword = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Forgot Password
        Text(
            text = "Forgot Password?",
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            color = TextPrimary,
            modifier = Modifier
                .align(Alignment.End)
                .clickable { /* TODO: Implementar recuperación de contraseña */ }
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Botón Log In
        NectarButton(
            text = if (uiState is AuthUiState.Loading) "Cargando..." else "Log In",
            onClick = {
                viewModel.login(username, password)
            },
            enabled = uiState !is AuthUiState.Loading
        )

        Spacer(modifier = Modifier.height(25.dp))

        // Enlace a Sign Up
        val signUpText = buildAnnotatedString {
            withStyle(style = SpanStyle(color = TextPrimary)) {
                append("Don't have an account? ")
            }
            withStyle(style = SpanStyle(color = NectarGreen, fontWeight = FontWeight.SemiBold)) {
                append("Signup")
            }
        }

        Text(
            text = signUpText,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onNavigateToSignUp() }
        )

            Spacer(modifier = Modifier.height(40.dp))
        }
        
        // Loading indicator
        if (uiState is AuthUiState.Loading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(BackgroundWhite.copy(alpha = 0.7f)),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = NectarGreen)
            }
        }
        
        // Snackbar para mensajes
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        )
    }
}

