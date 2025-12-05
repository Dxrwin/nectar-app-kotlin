package co.danydev.nectar.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.danydev.nectar.R
import co.danydev.nectar.ui.theme.NectarGreen
import co.danydev.nectar.ui.theme.TextPrimary

/**
 * Selector de cantidad con botones + y -
 */
@Composable
fun QuantitySelector(
    quantity: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Botón decrementar
        IconButton(
            onClick = onDecrement,
            modifier = Modifier
                .size(45.dp)
                .border(
                    width = 1.dp,
                    color = Color(0xFFE2E2E2),
                    shape = RoundedCornerShape(17.dp)
                ),
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = Color.Transparent
            )
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_minus),
                contentDescription = "Decrease",
                tint = Color(0xFFB3B3B3),
                modifier = Modifier.size(20.dp)
            )
        }

        // Cantidad
        Text(
            text = quantity.toString(),
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )

        // Botón incrementar
        IconButton(
            onClick = onIncrement,
            modifier = Modifier.size(45.dp),
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = NectarGreen
            )
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Increase",
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

