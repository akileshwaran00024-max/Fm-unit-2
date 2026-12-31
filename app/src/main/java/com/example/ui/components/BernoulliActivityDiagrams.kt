package com.example.ui.components

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ForceVectorColor
import com.example.ui.theme.HydroAccent
import com.example.ui.theme.HydroContainer
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.StreamlineColor
import com.example.ui.theme.VelocityColor
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

private fun DrawScope.labelPaint(color: Color, sizePx: Float, bold: Boolean = true) =
    Paint(Paint.ANTI_ALIAS_FLAG).apply {
        this.color = color.toArgb()
        textSize = sizePx
        textAlign = Paint.Align.CENTER
        typeface = if (bold) Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD) else Typeface.SANS_SERIF
    }

private fun DrawScope.arrow(start: Offset, end: Offset, color: Color, stroke: Float = 3f, head: Float = 11f) {
    drawLine(color, start, end, stroke)
    val a = atan2(end.y - start.y, end.x - start.x)
    val path = Path().apply {
        moveTo(end.x, end.y)
        lineTo(end.x - head * cos(a - PI / 6).toFloat(), end.y - head * sin(a - PI / 6).toFloat())
        lineTo(end.x - head * cos(a + PI / 6).toFloat(), end.y - head * sin(a + PI / 6).toFloat())
        close()
    }
    drawPath(path, color)
}

@Composable
fun AerofoilDiagram(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(155.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(SlateSurface)
            .border(1.dp, SlateBorder, RoundedCornerShape(8.dp))
    ) {
        val w = size.width
        val h = size.height
        val s = w / 680f

        // Upper streamlines (squeezed tightly)
        listOf(34f, 48f).forEach { dy ->
            val p = Path().apply {
                moveTo(50f * s, dy * s + 16f * s)
                cubicTo(220f * s, dy * s - 22f * s, 390f * s, dy * s - 14f * s, w - 50f * s, dy * s + 22f * s)
            }
            drawPath(p, StreamlineColor, style = Stroke(2.4f * s))
        }
        // Lower streamline
        val low = Path().apply {
            moveTo(50f * s, 114f * s)
            cubicTo(220f * s, 126f * s, 390f * s, 122f * s, w - 50f * s, 112f * s)
        }
        drawPath(low, StreamlineColor, style = Stroke(2.4f * s))

        // Aerofoil cross section
        val wing = Path().apply {
            moveTo(185f * s, 90f * s)
            cubicTo(230f * s, 46f * s, 360f * s, 52f * s, 495f * s, 90f * s)
            cubicTo(395f * s, 102f * s, 260f * s, 104f * s, 185f * s, 90f * s)
            close()
        }
        drawPath(wing, NavyPrimary)

        // Lift arrow upward
        arrow(Offset(320f * s, 72f * s), Offset(320f * s, 18f * s), VelocityColor, 4f * s, 13f * s)
        drawContext.canvas.nativeCanvas.apply {
            drawText("High V, Low P (Top)", 350f * s, 28f * s, labelPaint(ForceVectorColor, 18f * s))
            drawText("LIFT", 282f * s, 36f * s, labelPaint(VelocityColor, 20f * s))
            drawText("Low V, High P (Bottom)", 340f * s, 142f * s, labelPaint(NavyPrimary, 18f * s))
        }
    }
}

@Composable
fun CarburetorDiagram(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(155.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(SlateSurface)
            .border(1.dp, SlateBorder, RoundedCornerShape(8.dp))
    ) {
        val w = size.width
        val s = w / 680f

        // Vertical Venturi air duct
        val duct = Path().apply {
            moveTo(220f * s, 20f * s); lineTo(220f * s, 52f * s)
            lineTo(255f * s, 82f * s); lineTo(220f * s, 118f * s); lineTo(220f * s, 140f * s)
            lineTo(340f * s, 140f * s); lineTo(340f * s, 118f * s)
            lineTo(305f * s, 82f * s); lineTo(340f * s, 52f * s); lineTo(340f * s, 20f * s)
            close()
        }
        drawPath(duct, HydroContainer)
        drawPath(duct, NavyPrimary, style = Stroke(3f * s))

        // Float chamber on right
        drawRect(Color(0xFFFEF3C7), Offset(430f * s, 88f * s), Size(120f * s, 48f * s))
        drawRect(NavyPrimary, Offset(430f * s, 64f * s), Size(120f * s, 72f * s), style = Stroke(3f * s))

        // Fuel jet pipe into throat
        drawLine(ForceVectorColor, Offset(430f * s, 110f * s), Offset(280f * s, 110f * s), 4f * s)
        drawLine(ForceVectorColor, Offset(280f * s, 110f * s), Offset(280f * s, 82f * s), 4f * s)
        arrow(Offset(280f * s, 30f * s), Offset(280f * s, 70f * s), HydroAccent, 3.4f * s, 11f * s)

        // Fuel spray mist dots
        listOf(-12f, -4f, 6f, 14f).forEachIndexed { idx, dx ->
            drawCircle(ForceVectorColor, 3f * s, Offset((280f + dx) * s, (94f + idx * 5f) * s))
        }

        drawContext.canvas.nativeCanvas.apply {
            drawText("Air Intake", 140f * s, 46f * s, labelPaint(HydroAccent, 18f * s))
            drawText("Throat (P < Patm)", 140f * s, 88f * s, labelPaint(ForceVectorColor, 18f * s))
            drawText("Float Chamber", 490f * s, 56f * s, labelPaint(NavyPrimary, 17f * s))
            drawText("Petrol (Patm)", 490f * s, 118f * s, labelPaint(NavyPrimary, 16f * s))
            drawText("Air-Fuel Mist", 280f * s, 152f * s, labelPaint(NavyPrimary, 16f * s))
        }
    }
}

@Composable
fun AtomizerDiagram(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(155.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(SlateSurface)
            .border(1.dp, SlateBorder, RoundedCornerShape(8.dp))
    ) {
        val s = size.width / 680f

        // Bulb + air tube
        drawOval(NavyPrimary.copy(alpha = 0.14f), Offset(65f * s, 32f * s), Size(110f * s, 56f * s))
        drawOval(NavyPrimary, Offset(65f * s, 32f * s), Size(110f * s, 56f * s), style = Stroke(3f * s))
        drawRect(NavyPrimary, Offset(172f * s, 52f * s), Size(160f * s, 16f * s), style = Stroke(3f * s))
        arrow(Offset(195f * s, 60f * s), Offset(352f * s, 60f * s), HydroAccent, 3.2f * s, 11f * s)

        // Bottle & vertical dip tube
        drawRect(HydroContainer, Offset(290f * s, 96f * s), Size(125f * s, 44f * s))
        drawRect(NavyPrimary, Offset(290f * s, 84f * s), Size(125f * s, 56f * s), style = Stroke(3f * s))
        drawRect(HydroAccent, Offset(346f * s, 66f * s), Size(12f * s, 68f * s))
        drawRect(NavyPrimary, Offset(346f * s, 66f * s), Size(12f * s, 68f * s), style = Stroke(2f * s))

        // Atomized mist cone
        val droplets = listOf(
            395f to 52f, 415f to 64f, 435f to 44f, 445f to 70f, 470f to 58f,
            495f to 40f, 505f to 76f, 525f to 56f, 550f to 48f, 565f to 72f
        )
        droplets.forEach { (dx, dy) ->
            drawCircle(HydroAccent, 3.8f * s, Offset(dx * s, dy * s))
        }

        drawContext.canvas.nativeCanvas.apply {
            drawText("Squeeze Bulb", 120f * s, 112f * s, labelPaint(NavyPrimary, 17f * s))
            drawText("High-Speed Air Jet", 260f * s, 38f * s, labelPaint(HydroAccent, 18f * s))
            drawText("Fine Spray Mist", 495f * s, 108f * s, labelPaint(ForceVectorColor, 18f * s))
            drawText("Low P siphons liquid", 495f * s, 128f * s, labelPaint(NavyPrimary, 16f * s, false))
        }
    }
}
