package com.commando.appy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

var sajda by mutableIntStateOf(0)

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
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ShowRakaa(rakaa = sajda / 2)

        Button_Sajda(
            sajda = sajda,
            onAddSajda = { sajda += 1 },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        )

        Clear()
    }
}

@Composable
fun ShowRakaa(rakaa: Int) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .border(3.dp, Color.Black)
            .padding(56.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "عدد الركعات $rakaa",
            color = Color.Black,
            fontSize = 22.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun Button_Sajda(
    sajda: Int,
    onAddSajda: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onAddSajda,
        shape = RoundedCornerShape(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.White
        ),
        border = BorderStroke(3.dp, Color.Black),
        modifier = modifier
    ) {
        Text(
            text = "أضف سجدة $sajda",
            color = Color.Black,
            fontSize = 28.sp
        )
    }
}

@Composable
fun Clear() {
    Button(
        onClick = { sajda = 0 },
        shape = RoundedCornerShape(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.White
        ),
        border = BorderStroke(3.dp, Color.Black),
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
    ) {
        Text(
            text = "مسح",
            color = Color.Black,
            fontSize = 18.sp
        )
    }
}
