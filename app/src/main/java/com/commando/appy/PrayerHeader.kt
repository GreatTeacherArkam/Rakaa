package com.commando.appy

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ShowRakaa(
    salatLabel: String,
    rakaaText: String,
    step: PrayerStep,
    fontScale: Float
) {
    val borderStroke = borderForStep(step, widthDp = 4)
    val accent = accentColorForStep(step)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .border(borderStroke)
            .padding(vertical = 28.dp, horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = salatLabel,
                color = accent,
                fontFamily = IslamicFont,
                fontWeight = FontWeight.Bold,
                fontSize = (18f * fontScale).sp,
                textAlign = TextAlign.Center
            )
            Text(
                text = rakaaText,
                color = Color.Black,
                fontFamily = IslamicFont,
                fontWeight = FontWeight.Bold,
                fontSize = (28f * fontScale).sp,
                textAlign = TextAlign.Center
            )
        }
    }
}
