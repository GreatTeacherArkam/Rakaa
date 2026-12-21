package com.commando.appy

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
fun Button_Sajda(
    sajda: Int,
    step: PrayerStep,
    strings: AppStrings,
    fontScale: Float,
    showInstructions: Boolean,
    onAddSajda: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderStroke = borderForStep(step, widthDp = 7)
    val accent = accentColorForStep(step)

    ClickFeedbackButton(
        onClick = onAddSajda,
        cooldownMs = 300L,
        vibrationMs = 170L,
        border = borderStroke,
        modifier = modifier
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier.padding(12.dp)
        ) {
            when (step) {
                PrayerStep.SUJOOD -> SajedIcon(
                    modifier = Modifier.size(130.dp),
                    color = Color.Black
                )
                PrayerStep.STANDING -> StandingPrayIcon(
                    modifier = Modifier.size(130.dp),
                    color = StandingColor
                )
                PrayerStep.TASHAHHUD_AND_STAND -> Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TashahhudIcon(
                        modifier = Modifier.size(110.dp),
                        color = TashahhudColor
                    )
                    StandingPrayIcon(
                        modifier = Modifier.size(110.dp),
                        color = StandingColor
                    )
                }
                PrayerStep.FINAL_TASHAHHUD -> TashahhudIcon(
                    modifier = Modifier.size(130.dp),
                    color = FinalTashahhudColor
                )
            }

            Text(
                text = strings.addSajda(sajda),
                color = Color.Black,
                fontFamily = IslamicFont,
                fontWeight = FontWeight.Bold,
                fontSize = (32f * fontScale).sp,
                textAlign = TextAlign.Center
            )

            PrayerInstructionLabel(
                enabled = showInstructions,
                step = step,
                strings = strings,
                color = accent,
                fontScale = fontScale
            )
        }
    }
}
