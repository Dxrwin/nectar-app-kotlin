package co.danydev.nectar.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.danydev.nectar.ui.theme.BackgroundWhite
import co.danydev.nectar.ui.theme.NectarGreen
import co.danydev.nectar.ui.theme.TextPrimary
import co.danydev.nectar.ui.theme.TextSecondary

/**
 * Campo de texto personalizado de Nectar
 * Estilo con solo línea inferior (underline)
 */
@Composable
fun NectarTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false,
    showValidation: Boolean = false
) {
    var passwordVisible by remember { mutableStateOf(false) }
    
    // Validar email si es tipo Email
    val isValidEmail = keyboardType == KeyboardType.Email && 
                      value.isNotEmpty() && 
                      android.util.Patterns.EMAIL_ADDRESS.matcher(value).matches()

    Column(modifier = modifier) {
        // Label
        Text(
            text = label,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextSecondary
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // TextField con solo línea inferior
        TextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    text = placeholder,
                    color = TextSecondary,
                    fontSize = 18.sp
                )
            },
            visualTransformation = if (isPassword && !passwordVisible) 
                PasswordVisualTransformation() 
            else 
                VisualTransformation.None,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            trailingIcon = {
                when {
                    // Mostrar check verde si el email es válido
                    showValidation && isValidEmail -> {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Email válido",
                            tint = NectarGreen
                        )
                    }
                    // Mostrar ícono de visibilidad para password
                    isPassword -> {
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Text(
                                text = if (passwordVisible) "👁" else "👁‍🗨",
                                fontSize = 20.sp
                            )
                        }
                    }
                }
            },
            colors = TextFieldDefaults.colors(
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary,
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                disabledContainerColor = Color.Transparent,
                focusedIndicatorColor = Color(0xFFE2E2E2),
                unfocusedIndicatorColor = Color(0xFFE2E2E2),
                cursorColor = NectarGreen
            ),
            singleLine = true
        )
    }
}

