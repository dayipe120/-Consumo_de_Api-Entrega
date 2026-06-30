package com.example.apisers.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apisers.ui.theme.BibCardSurface
import com.example.apisers.ui.theme.BibDivider
import com.example.apisers.ui.theme.BibGold

@Composable
fun ErrorView(message: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(1.dp, BibDivider),
        colors = CardDefaults.cardColors(containerColor = BibCardSurface)
    ) {
        Text(
            text = "NO DISPONIBLE",
            color = BibGold,
            fontWeight = FontWeight.SemiBold,
            fontSize = 12.sp,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(top = 14.dp, start = 16.dp, end = 16.dp)
        )
        Text(
            text = message,
            color = Color(0xFFB0B0B0),
            fontSize = 13.sp,
            modifier = Modifier.padding(bottom = 14.dp, start = 16.dp, end = 16.dp, top = 4.dp)
        )
    }
}
