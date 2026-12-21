package com.commando.appy

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

@Composable
fun SalatPickerDialog(
    strings: AppStrings,
    selectedSalat: SalatType,
    fontScale: Float,
    onSelect: (SalatType) -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .border(3.dp, Color.Black)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = strings.chooseSalat,
                color = Color.Black,
                fontFamily = IslamicFont,
                fontWeight = FontWeight.Bold,
                fontSize = (24f * fontScale).sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            SalatType.entries.forEach { salat ->
                val isSelected = salat == selectedSalat
                ClickFeedbackButton(
                    onClick = { onSelect(salat) },
                    vibrationMs = 100L,
                    border = BorderStroke(
                        if (isSelected) 4.dp else 2.dp,
                        if (isSelected) StandingColor else Color.Black
                    ),
                    containerColor = if (isSelected) Color(0xFFE8F5E9) else Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                ) {
                    Text(
                        text = strings.salatName(salat),
                        color = Color.Black,
                        fontFamily = IslamicFont,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        fontSize = (18f * fontScale).sp
                    )
                }
            }

            ClickFeedbackButton(
                onClick = onDismiss,
                vibrationMs = 80L,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text(
                    text = strings.close,
                    color = Color.Black,
                    fontFamily = IslamicFont,
                    fontSize = (18f * fontScale).sp
                )
            }
        }
    }
}

@Composable
fun SettingsDialog(
    strings: AppStrings,
    currentLanguage: AppLanguage,
    fontScale: Float,
    showInstructions: Boolean,
    onLanguageChange: (AppLanguage) -> Unit,
    onFontScaleChange: (Float) -> Unit,
    onShowInstructionsChange: (Boolean) -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .border(3.dp, Color.Black)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = strings.settings,
                color = Color.Black,
                fontFamily = IslamicFont,
                fontWeight = FontWeight.Bold,
                fontSize = (24f * fontScale).sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            // Instructions toggle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color.Black)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.showInstructions,
                    color = Color.Black,
                    fontFamily = IslamicFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = (18f * fontScale).sp
                )
                Switch(
                    checked = showInstructions,
                    onCheckedChange = onShowInstructionsChange,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = StandingColor
                    )
                )
            }

            // Font size control
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color.Black)
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "${strings.fontSize}: ${(fontScale * 100).toInt()}%",
                    color = Color.Black,
                    fontFamily = IslamicFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = (18f * fontScale).sp
                )
                Slider(
                    value = fontScale,
                    onValueChange = onFontScaleChange,
                    valueRange = 0.85f..1.8f,
                    colors = SliderDefaults.colors(
                        thumbColor = Color.Black,
                        activeTrackColor = Color.Black
                    )
                )
            }

            // Language selector (10 most spoken languages)
            Text(
                text = strings.language,
                color = Color.Black,
                fontFamily = IslamicFont,
                fontWeight = FontWeight.Bold,
                fontSize = (18f * fontScale).sp
            )

            AppLanguage.entries.forEach { lang ->
                val isSelected = lang == currentLanguage
                ClickFeedbackButton(
                    onClick = { onLanguageChange(lang) },
                    vibrationMs = 80L,
                    border = BorderStroke(
                        if (isSelected) 4.dp else 2.dp,
                        if (isSelected) FinalTashahhudColor else Color.Black
                    ),
                    containerColor = if (isSelected) Color(0xFFEFF6FF) else Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(
                        text = lang.nativeName,
                        color = Color.Black,
                        fontFamily = IslamicFont,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        fontSize = (18f * fontScale).sp
                    )
                }
            }

            ClickFeedbackButton(
                onClick = onDismiss,
                vibrationMs = 80L,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(
                    text = strings.close,
                    color = Color.Black,
                    fontFamily = IslamicFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = (18f * fontScale).sp
                )
            }
        }
    }
}
