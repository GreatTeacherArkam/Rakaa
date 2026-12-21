package com.commando.appy

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BottomActionBar(
    clearLabel: String,
    fontScale: Float,
    onChooseSalat: () -> Unit,
    onClear: () -> Unit,
    onOpenSettings: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(68.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Left small button: choose salat
        ClickFeedbackButton(
            onClick = onChooseSalat,
            vibrationMs = 100L,
            contentPadding = PaddingValues(0.dp),
            modifier = Modifier
                .width(68.dp)
                .fillMaxHeight()
        ) {
            SalatListIcon(
                modifier = Modifier.size(34.dp),
                color = Color.Black
            )
        }

        // Middle big button: clear
        ClickFeedbackButton(
            onClick = onClear,
            vibrationMs = 180L,
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        ) {
            Text(
                text = clearLabel,
                color = Color.Black,
                fontFamily = IslamicFont,
                fontWeight = FontWeight.Bold,
                fontSize = (22f * fontScale).sp,
                textAlign = TextAlign.Center
            )
        }

        // Right small button: settings
        ClickFeedbackButton(
            onClick = onOpenSettings,
            vibrationMs = 100L,
            contentPadding = PaddingValues(0.dp),
            modifier = Modifier
                .width(68.dp)
                .fillMaxHeight()
        ) {
            SettingsGearIcon(
                modifier = Modifier.size(32.dp),
                color = Color.Black
            )
        }
    }
}
