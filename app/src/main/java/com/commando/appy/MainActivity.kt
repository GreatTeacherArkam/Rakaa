package com.commando.appy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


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
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ShowRakaa(rakaa = sajda / 2)

        Button_Sajda(
            sajda = sajda,
            onAddSajda = { sajda += 1 }
        )
        Clear()
    }
}

@Composable
fun Button_Sajda(
    sajda: Int,
    onAddSajda: () -> Unit,
) {
    Button(
        onClick = onAddSajda,
        shape = RoundedCornerShape(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.White
        ),
        border = BorderStroke(3.dp, Color.Black)
    ) {
        Text(
            text = "أضف سجدة $sajda",
            color = Color.Black,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun ShowRakaa(rakaa: Int) {
    Column(
        modifier = Modifier
            .padding(6.dp)
            .border(3.dp, Color.Black)
    ) {
        Text(
            text = "عدد الركعات $rakaa",
            color = Color.Black,
            modifier = Modifier.padding(16.dp)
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
        modifier = Modifier.padding(top = 62.dp) // Adds space only above the button
    ) {
        Text(
            text = "مسح",
            color = Color.Black,
            modifier = Modifier.padding(16.dp)
        )
    }
}