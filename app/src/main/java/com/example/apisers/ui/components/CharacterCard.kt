package com.example.apisers.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.apisers.domain.model.Character
import com.example.apisers.ui.theme.BibCardSurface
import com.example.apisers.ui.theme.BibCharcoal
import com.example.apisers.ui.theme.BibDivider
import com.example.apisers.ui.theme.BibGold
import com.example.apisers.ui.theme.BibGoldLight
import com.example.apisers.ui.theme.BibGrey

@Composable
fun CharacterCard(
    character: Character,
    onClick: () -> Unit = {}
) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, BibDivider),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(containerColor = BibCardSurface)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(BibCharcoal)
            ) {
                AsyncImage(
                    model = character.image.ifEmpty { null },
                    contentDescription = character.name,
                    modifier = Modifier.size(76.dp),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(76.dp)
                        .background(BibGold)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = character.name,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    letterSpacing = 0.5.sp,
                    color = Color.White
                )
                Text(
                    text = character.status.uppercase(),
                    fontSize = 11.sp,
                    letterSpacing = 1.5.sp,
                    color = BibGold,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row {
                    TagChip(text = character.species)
                    Spacer(modifier = Modifier.width(6.dp))
                    TagChip(text = character.originName)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = character.gender,
                    fontSize = 11.sp,
                    color = BibGrey
                )
            }
        }
    }
}

@Composable
fun TagChip(text: String) {
    if (text == "—") return
    Text(
        text = text,
        fontSize = 10.sp,
        letterSpacing = 0.5.sp,
        color = BibGoldLight,
        modifier = Modifier
            .clip(RoundedCornerShape(2.dp))
            .background(BibCharcoal)
            .padding(horizontal = 8.dp, vertical = 3.dp)
    )
}
