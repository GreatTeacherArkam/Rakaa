package com.commando.appy

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp

/** Returns a very short (1–2 word) instruction label for the given prayer step. */
fun instructionTextFor(step: PrayerStep, strings: AppStrings): String = when (step) {
    PrayerStep.SUJOOD -> strings.stepSujood
    PrayerStep.STANDING -> strings.stepStanding
    PrayerStep.TASHAHHUD_AND_STAND -> strings.stepTashahhudAndStand
    PrayerStep.FINAL_TASHAHHUD -> strings.stepFinalTashahhud
}

/** Optional instruction label module controlled from Settings. */
@Composable
fun PrayerInstructionLabel(
    enabled: Boolean,
    step: PrayerStep,
    strings: AppStrings,
    color: Color,
    fontScale: Float,
    modifier: Modifier = Modifier
) {
    if (!enabled) return
    Text(
        text = instructionTextFor(step, strings),
        color = color,
        fontFamily = IslamicFont,
        fontWeight = FontWeight.Bold,
        fontSize = (22f * fontScale).sp,
        textAlign = TextAlign.Center,
        modifier = modifier
    )
}
