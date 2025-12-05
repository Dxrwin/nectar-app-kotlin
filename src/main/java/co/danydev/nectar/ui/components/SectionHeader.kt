package co.danydev.nectar.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import co.danydev.nectar.ui.theme.NectarGreen
import co.danydev.nectar.ui.theme.TextPrimary

/**
 * Header de sección con título y botón "See all"
 */
@Composable
fun SectionHeader(
    title: String,
    onSeeAllClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )
        
        TextButton(onClick = onSeeAllClick) {
            Text(
                text = "See all",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = NectarGreen
            )
        }
    }
}

