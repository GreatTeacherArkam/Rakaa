package com.commando.appy

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/** Prayer position image of someone in sujood (prostration). */
@Composable
fun SajedIcon(
    modifier: Modifier = Modifier,
    color: Color = Color.Black
) {
    Image(
        painter = painterResource(id = R.drawable.sujud_prostration),
        contentDescription = "Sujood",
        contentScale = ContentScale.Fit,
        modifier = modifier
    )
}

/** Prayer position image of someone standing/bowing (ruku/qiyam). */
@Composable
fun StandingPrayIcon(
    modifier: Modifier = Modifier,
    color: Color = Color(0xFF0E7A4D)
) {
    Image(
        painter = painterResource(id = R.drawable.ruku_bowing),
        contentDescription = "Standing / Ruku",
        contentScale = ContentScale.Fit,
        modifier = modifier
    )
}

/** Prayer position image of someone sitting for tashahhud (julus). */
@Composable
fun TashahhudIcon(
    modifier: Modifier = Modifier,
    color: Color = Color(0xFFB45309)
) {
    Image(
        painter = painterResource(id = R.drawable.julus_side_view_blue),
        contentDescription = "Tashahhud",
        contentScale = ContentScale.Fit,
        modifier = modifier
    )
}

/** Simple SVG-style gear icon for Settings. */
@Composable
fun SettingsGearIcon(
    modifier: Modifier = Modifier,
    color: Color = Color.Black
) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val rOuter = size.minDimension * 0.40f
        val rInner = size.minDimension * 0.24f

        for (i in 0 until 8) {
            val angle = i * (PI / 4.0)
            val start = Offset(
                cx + (rOuter * 0.78f * cos(angle)).toFloat(),
                cy + (rOuter * 0.78f * sin(angle)).toFloat()
            )
            val end = Offset(
                cx + (rOuter * 1.12f * cos(angle)).toFloat(),
                cy + (rOuter * 1.12f * sin(angle)).toFloat()
            )
            drawLine(color, start, end, strokeWidth = size.minDimension * 0.14f, cap = StrokeCap.Butt)
        }
        drawCircle(color, radius = rOuter * 0.82f, style = Stroke(width = size.minDimension * 0.13f))
        drawCircle(color, radius = rInner * 0.65f, style = Stroke(width = size.minDimension * 0.10f))
    }
}

/** Simple SVG-style mosque dome icon for the Salat chooser button. */
@Composable
fun SalatListIcon(
    modifier: Modifier = Modifier,
    color: Color = Color.Black
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = w * 0.08f, cap = StrokeCap.Round, join = StrokeJoin.Round)

        // Base
        drawRect(
            color = color,
            topLeft = Offset(w * 0.18f, h * 0.56f),
            size = Size(w * 0.64f, h * 0.30f),
            style = stroke
        )
        // Dome
        val dome = Path().apply {
            moveTo(w * 0.22f, h * 0.56f)
            quadraticTo(w * 0.50f, h * 0.08f, w * 0.78f, h * 0.56f)
        }
        drawPath(dome, color = color, style = stroke)
        // Crescent tip / minaret top
        drawLine(color, Offset(w * 0.50f, h * 0.10f), Offset(w * 0.50f, h * 0.28f), strokeWidth = w * 0.07f, cap = StrokeCap.Round)
    }
}
