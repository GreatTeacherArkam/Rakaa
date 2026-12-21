package com.commando.appy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PrayerCounterScreen()
        }
    }
}

@Composable
fun PrayerCounterScreen() {
    val context = LocalContext.current

    var sajda by remember { mutableIntStateOf(PrayerPreferences.loadSajda(context)) }
    var selectedSalat by remember { mutableStateOf(PrayerPreferences.loadSalat(context)) }
    var language by remember { mutableStateOf(PrayerPreferences.loadLanguage(context)) }
    var fontScale by remember { mutableFloatStateOf(PrayerPreferences.loadFontScale(context)) }
    var showInstructions by remember { mutableStateOf(PrayerPreferences.loadShowInstructions(context)) }

    var showSalatDialog by remember { mutableStateOf(false) }
    var showSettingsDialog by remember { mutableStateOf(false) }

    val strings = remember(language) { stringsFor(language) }
    val step = remember(sajda, selectedSalat) { getPrayerStep(sajda, selectedSalat) }
    val layoutDirection = if (language.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr

    fun updateSajda(value: Int) {
        sajda = value
        PrayerPreferences.saveSajda(context, value)
    }

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .systemBarsPadding()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ShowRakaa(
                salatLabel = strings.salatName(selectedSalat),
                rakaaText = strings.rakaaCount(sajda / 2),
                step = step,
                fontScale = fontScale
            )

            Button_Sajda(
                sajda = sajda,
                step = step,
                strings = strings,
                fontScale = fontScale,
                showInstructions = showInstructions,
                onAddSajda = { updateSajda(sajda + 1) },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            )

            BottomActionBar(
                clearLabel = strings.clear,
                fontScale = fontScale,
                onChooseSalat = { showSalatDialog = true },
                onClear = { updateSajda(0) },
                onOpenSettings = { showSettingsDialog = true }
            )
        }

        if (showSalatDialog) {
            SalatPickerDialog(
                strings = strings,
                selectedSalat = selectedSalat,
                fontScale = fontScale,
                onSelect = { salat ->
                    selectedSalat = salat
                    PrayerPreferences.saveSalat(context, salat)
                    updateSajda(0)
                    showSalatDialog = false
                },
                onDismiss = { showSalatDialog = false }
            )
        }

        if (showSettingsDialog) {
            SettingsDialog(
                strings = strings,
                currentLanguage = language,
                fontScale = fontScale,
                showInstructions = showInstructions,
                onLanguageChange = { lang ->
                    language = lang
                    PrayerPreferences.saveLanguage(context, lang)
                },
                onFontScaleChange = { scale ->
                    fontScale = scale
                    PrayerPreferences.saveFontScale(context, scale)
                },
                onShowInstructionsChange = { enabled ->
                    showInstructions = enabled
                    PrayerPreferences.saveShowInstructions(context, enabled)
                },
                onDismiss = { showSettingsDialog = false }
            )
        }
    }
}
