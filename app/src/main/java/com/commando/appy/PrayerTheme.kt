package com.commando.appy

import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp

val IslamicFont = FontFamily.Serif

val RainbowColors = listOf(
    Color(0xFFE53935),
    Color(0xFFFB8C00),
    Color(0xFFFDD835),
    Color(0xFF43A047),
    Color(0xFF1E88E5),
    Color(0xFF8E24AA),
    Color(0xFFE53935)
)

val StandingColor = Color(0xFF0E7A4D)
val TashahhudColor = Color(0xFFB45309)
val FinalTashahhudColor = Color(0xFF1D4ED8)

fun borderForStep(step: PrayerStep, widthDp: Int = 5): BorderStroke {
    return when (step) {
        PrayerStep.SUJOOD -> BorderStroke(
            width = widthDp.dp,
            brush = Brush.linearGradient(RainbowColors)
        )
        PrayerStep.STANDING -> BorderStroke(widthDp.dp, StandingColor)
        PrayerStep.TASHAHHUD_AND_STAND -> BorderStroke(widthDp.dp, TashahhudColor)
        PrayerStep.FINAL_TASHAHHUD -> BorderStroke(widthDp.dp, FinalTashahhudColor)
    }
}

fun accentColorForStep(step: PrayerStep): Color = when (step) {
    PrayerStep.SUJOOD -> Color.Black
    PrayerStep.STANDING -> StandingColor
    PrayerStep.TASHAHHUD_AND_STAND -> TashahhudColor
    PrayerStep.FINAL_TASHAHHUD -> FinalTashahhudColor
}
