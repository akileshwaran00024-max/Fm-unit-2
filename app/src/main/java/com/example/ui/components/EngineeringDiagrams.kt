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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.example.ui.theme.EquipotentialColor
import com.example.ui.theme.ForceVectorColor
import com.example.ui.theme.HydroAccent
import com.example.ui.theme.HydroContainer
import com.example.ui.theme.MercuryColor
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.StreamlineColor
import com.example.ui.theme.VelocityColor
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

private fun DrawScope.makeTextPaint(
    color: Color = NavyPrimary,
    sizePx: Float = 26f,
    bold: Boolean = false,
    align: Paint.Align = Paint.Align.CENTER
): Paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
    this.color = color.toArgb()
    this.textSize = sizePx
    this.textAlign = align
    this.typeface = if (bold) Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
    else Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
}

private fun DrawScope.drawArrow(
    start: Offset,
    end: Offset,
    color: Color,
    strokeWidth: Float = 3.5f,
    headSize: Float = 13f
) {
    drawLine(color = color, start = start, end = end, strokeWidth = strokeWidth, cap = StrokeCap.Round)
    val angle = atan2(end.y - start.y, end.x - start.x)
    val path = Path().apply {
        moveTo(end.x, end.y)
        lineTo(
            end.x - headSize * cos(angle - PI / 6).toFloat(),
            end.y - headSize * sin(angle - PI / 6).toFloat()
        )
        lineTo(
            end.x - headSize * cos(angle + PI / 6).toFloat(),
            end.y - headSize * sin(angle + PI / 6).toFloat()
        )
        close()
    }
    drawPath(path, color)
}

@Composable
fun EulerStreamlineDiagram(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(220.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(SlateSurface)
            .border(1.dp, SlateBorder, RoundedCornerShape(8.dp))
    ) {
        val w = size.width
        val h = size.height
        val s = w / 720f

        // Datum line
        drawLine(
            color = SlateMuted,
            start = Offset(40f * s, h - 32f * s),
            end = Offset(w - 40f * s, h - 32f * s),
            strokeWidth = 2f * s,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f))
        )
        drawContext.canvas.nativeCanvas.drawText(
            "Datum (z = 0)", 110f * s, h - 10f * s,
            makeTextPaint(SlateMuted, 20f * s, false, Paint.Align.CENTER)
        )

        // Streamline curve
        val streamPath = Path().apply {
            moveTo(60f * s, h - 72f * s)
            cubicTo(240f * s, h - 110f * s, 450f * s, 70f * s, w - 50f * s, 44f * s)
        }
        drawPath(
            streamPath,
            color = StreamlineColor.copy(alpha = 0.5f),
            style = Stroke(width = 3f * s, pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f)))
        )

        // Inclined fluid cylinder element
        val cx = w * 0.50f
        val cy = h * 0.48f
        val theta = -22f * (PI / 180f).toFloat()
        val len = 175f * s
        val halfThick = 34f * s
        val dx = cos(theta)
        val dy = sin(theta)
        val nx = -sin(theta)
        val ny = cos(theta)

        val p1 = Offset(cx - len / 2 * dx + halfThick * nx, cy - len / 2 * dy + halfThick * ny)
        val p2 = Offset(cx + len / 2 * dx + halfThick * nx, cy + len / 2 * dy + halfThick * ny)
        val p3 = Offset(cx + len / 2 * dx - halfThick * nx, cy + len / 2 * dy - halfThick * ny)
        val p4 = Offset(cx - len / 2 * dx - halfThick * nx, cy - len / 2 * dy - halfThick * ny)

        val cylPath = Path().apply {
            moveTo(p1.x, p1.y); lineTo(p2.x, p2.y); lineTo(p3.x, p3.y); lineTo(p4.x, p4.y); close()
        }
        drawPath(cylPath, HydroContainer)
        drawPath(cylPath, NavyPrimary, style = Stroke(3.2f * s))

        // Inlet pressure force arrow
        val midIn = Offset((p1.x + p4.x) / 2, (p1.y + p4.y) / 2)
        drawArrow(Offset(midIn.x - 86f * s * dx, midIn.y - 86f * s * dy), midIn, NavyPrimary, 3.8f * s, 14f * s)

        // Outlet pressure force arrow
        val midOut = Offset((p2.x + p3.x) / 2, (p2.y + p3.y) / 2)
        drawArrow(Offset(midOut.x + 86f * s * dx, midOut.y + 86f * s * dy), midOut, ForceVectorColor, 3.8f * s, 14f * s)

        // Gravity force W arrow downward
        drawArrow(Offset(cx, cy), Offset(cx, cy + 88f * s), ForceVectorColor, 3.6f * s, 13f * s)

        // Gravity component along -s
        val wProjEnd = Offset(cx - 48f * s * dx, cy - 48f * s * dy)
        drawArrow(Offset(cx, cy), wProjEnd, VelocityColor, 3.0f * s, 11f * s)
        drawLine(
            SlateMuted,
            wProjEnd,
            Offset(cx, cy + 88f * s),
            1.8f * s,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 5f))
        )

        // Angle arc for θ near horizontal at center
        drawLine(SlateMuted, Offset(cx - 70f * s, cy), Offset(cx + 85f * s, cy), 1.6f * s, pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 5f)))
        drawContext.canvas.nativeCanvas.apply {
            drawText("p·dA", midIn.x - 90f * s, midIn.y + 18f * s, makeTextPaint(NavyPrimary, 22f * s, true))
            drawText("(p + ∂p/∂s·ds)dA", midOut.x + 115f * s, midOut.y - 16f * s, makeTextPaint(ForceVectorColor, 20f * s, true))
            drawText("ds", cx - 10f * s, cy - 42f * s, makeTextPaint(NavyPrimary, 21f * s, true))
            drawText("dA", p4.x - 18f * s, p4.y - 12f * s, makeTextPaint(NavyPrimary, 20f * s, true))
            drawText("W = ρg·dA·ds", cx + 78f * s, cy + 88f * s, makeTextPaint(ForceVectorColor, 19f * s, true))
            drawText("W·cosθ", wProjEnd.x - 42f * s, wProjEnd.y + 26f * s, makeTextPaint(VelocityColor, 19f * s, true))
            drawText("θ", cx + 62f * s, cy - 6f * s, makeTextPaint(NavyPrimary, 21f * s, true))
            drawText("Streamline (s) →", w - 120f * s, 32f * s, makeTextPaint(StreamlineColor, 20f * s, true))
        }
    }
}

@Composable
fun VenturimeterDiagram(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(250.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(SlateSurface)
            .border(1.dp, SlateBorder, RoundedCornerShape(8.dp))
    ) {
        val w = size.width
        val h = size.height
        val s = w / 720f

        val pipeCy = h * 0.34f
        val r1 = 44f * s
        val r2 = 20f * s
        val xStart = 55f * s
        val xInEnd = 155f * s
        val xThStart = 250f * s
        val xThEnd = 315f * s
        val xOutStart = 545f * s
        val xEnd = 665f * s

        // Water fill inside venturi
        val fillPath = Path().apply {
            moveTo(xStart, pipeCy - r1)
            lineTo(xInEnd, pipeCy - r1)
            lineTo(xThStart, pipeCy - r2)
            lineTo(xThEnd, pipeCy - r2)
            lineTo(xOutStart, pipeCy - r1)
            lineTo(xEnd, pipeCy - r1)
            lineTo(xEnd, pipeCy + r1)
            lineTo(xOutStart, pipeCy + r1)
            lineTo(xThEnd, pipeCy + r2)
            lineTo(xThStart, pipeCy + r2)
            lineTo(xInEnd, pipeCy + r1)
            lineTo(xStart, pipeCy + r1)
            close()
        }
        drawPath(fillPath, HydroContainer)
        // Top & bottom pipe walls
        val topWall = Path().apply {
            moveTo(xStart, pipeCy - r1); lineTo(xInEnd, pipeCy - r1)
            lineTo(xThStart, pipeCy - r2); lineTo(xThEnd, pipeCy - r2)
            lineTo(xOutStart, pipeCy - r1); lineTo(xEnd, pipeCy - r1)
        }
        val botWall = Path().apply {
            moveTo(xStart, pipeCy + r1); lineTo(xInEnd, pipeCy + r1)
            lineTo(xThStart, pipeCy + r2); lineTo(xThEnd, pipeCy + r2)
            lineTo(xOutStart, pipeCy + r1); lineTo(xEnd, pipeCy + r1)
        }
        drawPath(topWall, NavyPrimary, style = Stroke(4f * s))
        drawPath(botWall, NavyPrimary, style = Stroke(4f * s))

        // Flow centerline & arrows
        drawLine(NavyPrimary.copy(alpha = 0.45f), Offset(xStart - 10f * s, pipeCy), Offset(xEnd + 10f * s, pipeCy), 1.6f * s, pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
        drawArrow(Offset(72f * s, pipeCy), Offset(128f * s, pipeCy), HydroAccent, 3.2f * s, 12f * s)
        drawArrow(Offset(258f * s, pipeCy), Offset(306f * s, pipeCy), VelocityColor, 3.6f * s, 12f * s)
        drawArrow(Offset(575f * s, pipeCy), Offset(635f * s, pipeCy), HydroAccent, 3.2f * s, 12f * s)

        // U-tube Differential Manometer taps from bottom of section 1 & 2
        val tap1X = 128f * s
        val tap2X = 282f * s
        val uBottom = h - 30f * s
        val hgLeftTop = h - 72f * s
        val hgRightTop = h - 134f * s
        val tubeW = 14f * s

        // Water columns in manometer limbs
        drawRect(HydroContainer, Offset(tap1X - tubeW / 2, pipeCy + r1), Size(tubeW, hgLeftTop - (pipeCy + r1)))
        drawRect(HydroContainer, Offset(tap2X - tubeW / 2, pipeCy + r2), Size(tubeW, hgRightTop - (pipeCy + r2)))

        // Mercury column (U-shape)
        drawRect(MercuryColor, Offset(tap1X - tubeW / 2, hgLeftTop), Size(tubeW, uBottom - hgLeftTop))
        drawRect(MercuryColor, Offset(tap2X - tubeW / 2, hgRightTop), Size(tubeW, uBottom - hgRightTop))
        drawRect(MercuryColor, Offset(tap1X - tubeW / 2, uBottom - tubeW / 2), Size(tap2X - tap1X + tubeW, tubeW))

        // Outlines of U-tube
        drawLine(NavyPrimary, Offset(tap1X - tubeW / 2, pipeCy + r1), Offset(tap1X - tubeW / 2, uBottom + tubeW / 2), 2.5f * s)
        drawLine(NavyPrimary, Offset(tap1X + tubeW / 2, pipeCy + r1), Offset(tap1X + tubeW / 2, uBottom - tubeW / 2), 2.5f * s)
        drawLine(NavyPrimary, Offset(tap2X - tubeW / 2, pipeCy + r2), Offset(tap2X - tubeW / 2, uBottom - tubeW / 2), 2.5f * s)
        drawLine(NavyPrimary, Offset(tap2X + tubeW / 2, pipeCy + r2), Offset(tap2X + tubeW / 2, uBottom + tubeW / 2), 2.5f * s)
        drawLine(NavyPrimary, Offset(tap1X - tubeW / 2, uBottom + tubeW / 2), Offset(tap2X + tubeW / 2, uBottom + tubeW / 2), 2.5f * s)
        drawLine(NavyPrimary, Offset(tap1X + tubeW / 2, uBottom - tubeW / 2), Offset(tap2X - tubeW / 2, uBottom - tubeW / 2), 2.5f * s)

        // Deflection dimension x
        drawLine(ForceVectorColor, Offset(tap2X + 26f * s, hgLeftTop), Offset(tap2X + 26f * s, hgRightTop), 2.5f * s)
        drawLine(ForceVectorColor, Offset(tap1X, hgLeftTop), Offset(tap2X + 34f * s, hgLeftTop), 1.5f * s, pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 4f)))
        drawLine(ForceVectorColor, Offset(tap2X + 8f * s, hgRightTop), Offset(tap2X + 34f * s, hgRightTop), 1.5f * s, pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 4f)))

        drawContext.canvas.nativeCanvas.apply {
            drawText("Sec (1) d₁", 110f * s, pipeCy - r1 - 12f * s, makeTextPaint(NavyPrimary, 20f * s, true))
            drawText("Convergent", 200f * s, pipeCy - r1 - 24f * s, makeTextPaint(HydroAccent, 18f * s, false))
            drawText("20°–22°", 200f * s, pipeCy - r1 - 4f * s, makeTextPaint(HydroAccent, 17f * s, true))
            drawText("Throat (2) d₂", 282f * s, pipeCy - r2 - 14f * s, makeTextPaint(VelocityColor, 19f * s, true))
            drawText("Divergent Cone (5°–7°)", 430f * s, pipeCy - r1 - 12f * s, makeTextPaint(NavyPrimary, 19f * s, true))
            drawText("Flow →", 610f * s, pipeCy - r1 - 12f * s, makeTextPaint(HydroAccent, 19f * s, true))
            drawText("x (Hg)", tap2X + 68f * s, (hgLeftTop + hgRightTop) / 2 + 6f * s, makeTextPaint(ForceVectorColor, 22f * s, true))
            drawText("Heavy Liquid (Mercury, Sm = 13.6)", 495f * s, uBottom - 18f * s, makeTextPaint(MercuryColor, 18f * s, true))
            drawText("h = x(Sm/S − 1)", 495f * s, uBottom + 14f * s, makeTextPaint(NavyPrimary, 21f * s, true))
        }
    }
}

@Composable
fun OrificeAndPitotDiagram(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(225.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(SlateSurface)
            .border(1.dp, SlateBorder, RoundedCornerShape(8.dp))
    ) {
        val w = size.width
        val h = size.height
        val s = w / 720f

        // Left half: Orifice Meter
        val cy = h * 0.54f
        val rPipe = 52f * s
        val rOrif = 22f * s
        drawRect(HydroContainer, Offset(28f * s, cy - rPipe), Size(304f * s, rPipe * 2))
        drawLine(NavyPrimary, Offset(28f * s, cy - rPipe), Offset(332f * s, cy - rPipe), 3.5f * s)
        drawLine(NavyPrimary, Offset(28f * s, cy + rPipe), Offset(332f * s, cy + rPipe), 3.5f * s)

        // Sharp orifice plate
        drawRect(NavyPrimary, Offset(152f * s, cy - rPipe), Size(10f * s, rPipe - rOrif))
        drawRect(NavyPrimary, Offset(152f * s, cy + rOrif), Size(10f * s, rPipe - rOrif))

        // Contracting streamlines through vena contracta
        val topS = Path().apply {
            moveTo(40f * s, cy - 32f * s)
            cubicTo(118f * s, cy - 30f * s, 160f * s, cy - rOrif + 4f * s, 218f * s, cy - 14f * s)
            cubicTo(258f * s, cy - 16f * s, 290f * s, cy - 30f * s, 326f * s, cy - 34f * s)
        }
        val botS = Path().apply {
            moveTo(40f * s, cy + 32f * s)
            cubicTo(118f * s, cy + 30f * s, 160f * s, cy + rOrif - 4f * s, 218f * s, cy + 14f * s)
            cubicTo(258f * s, cy + 16f * s, 290f * s, cy + 30f * s, 326f * s, cy + 34f * s)
        }
        drawPath(topS, StreamlineColor, style = Stroke(2.4f * s))
        drawPath(botS, StreamlineColor, style = Stroke(2.4f * s))
        drawLine(ForceVectorColor, Offset(218f * s, cy - rPipe), Offset(218f * s, cy + rPipe), 2f * s, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 5f)))
        drawArrow(Offset(64f * s, cy), Offset(132f * s, cy), HydroAccent, 3f * s, 11f * s)

        // Divider between both diagrams
        drawLine(SlateBorder, Offset(w / 2, 16f * s), Offset(w / 2, h - 16f * s), 2f * s)

        // Right half: Pitot Tube
        val pLeft = w / 2 + 28f * s
        val pRight = w - 28f * s
        drawRect(HydroContainer, Offset(pLeft, cy - rPipe), Size(pRight - pLeft, rPipe * 2))
        drawLine(NavyPrimary, Offset(pLeft, cy - rPipe), Offset(pRight, cy - rPipe), 3.5f * s)
        drawLine(NavyPrimary, Offset(pLeft, cy + rPipe), Offset(pRight, cy + rPipe), 3.5f * s)

        // Static piezometer tube (left)
        val statX = pLeft + 74f * s
        val statTop = 58f * s
        drawRect(HydroContainer, Offset(statX - 8f * s, statTop + 26f * s), Size(16f * s, cy - rPipe - (statTop + 26f * s)))
        drawLine(NavyPrimary, Offset(statX - 8f * s, statTop), Offset(statX - 8f * s, cy - rPipe), 2.4f * s)
        drawLine(NavyPrimary, Offset(statX + 8f * s, statTop), Offset(statX + 8f * s, cy - rPipe), 2.4f * s)

        // L-shaped Pitot tube (right)
        val pitX = pLeft + 188f * s
        val pitTop = 34f * s
        val pitLevel = statTop - 12f * s
        drawRect(HydroContainer, Offset(pitX - 8f * s, pitLevel), Size(16f * s, cy + 8f * s - pitLevel))
        drawRect(HydroContainer, Offset(pitX - 52f * s, cy - 8f * s), Size(52f * s, 16f * s))
        drawLine(NavyPrimary, Offset(pitX - 8f * s, pitTop), Offset(pitX - 8f * s, cy - 8f * s), 2.6f * s)
        drawLine(NavyPrimary, Offset(pitX + 8f * s, pitTop), Offset(pitX + 8f * s, cy + 8f * s), 2.6f * s)
        drawLine(NavyPrimary, Offset(pitX - 52f * s, cy - 8f * s), Offset(pitX - 8f * s, cy - 8f * s), 2.6f * s)
        drawLine(NavyPrimary, Offset(pitX - 52f * s, cy + 8f * s), Offset(pitX + 8f * s, cy + 8f * s), 2.6f * s)

        // Stagnation point dot S
        drawCircle(ForceVectorColor, radius = 6f * s, center = Offset(pitX - 54f * s, cy))
        drawArrow(Offset(pLeft + 18f * s, cy), Offset(pitX - 66f * s, cy), VelocityColor, 3f * s, 11f * s)

        // Head difference h
        drawLine(ForceVectorColor, Offset(statX + 12f * s, statTop + 26f * s), Offset(pitX - 18f * s, statTop + 26f * s), 1.6f * s, pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 4f)))
        drawLine(ForceVectorColor, Offset(pitX - 42f * s, pitLevel), Offset(pitX - 42f * s, statTop + 26f * s), 2.5f * s)

        drawContext.canvas.nativeCanvas.apply {
            drawText("ORIFICE METER", 180f * s, 30f * s, makeTextPaint(NavyPrimary, 21f * s, true))
            drawText("d₀", 157f * s, cy + rPipe + 24f * s, makeTextPaint(NavyPrimary, 20f * s, true))
            drawText("Vena Contracta", 232f * s, cy - rPipe - 10f * s, makeTextPaint(ForceVectorColor, 17f * s, true))
            drawText("(min area)", 232f * s, cy + rPipe + 24f * s, makeTextPaint(ForceVectorColor, 16f * s, false))

            drawText("PITOT TUBE", w * 0.75f, 30f * s, makeTextPaint(NavyPrimary, 21f * s, true))
            drawText("Static", statX, cy - rPipe + 20f * s, makeTextPaint(NavyPrimary, 16f * s, true))
            drawText("h = V²/2g", pitX - 58f * s, pitLevel + 24f * s, makeTextPaint(ForceVectorColor, 17f * s, true))
            drawText("S (V=0)", pitX - 66f * s, cy + 28f * s, makeTextPaint(ForceVectorColor, 18f * s, true))
            drawText("Stagnation Pt", pitX + 10f * s, cy + rPipe + 24f * s, makeTextPaint(NavyPrimary, 17f * s, true))
        }
    }
}

@Composable
fun PipeBendForceDiagram(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(250.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(SlateSurface)
            .border(1.dp, SlateBorder, RoundedCornerShape(8.dp))
    ) {
        val w = size.width
        val h = size.height
        val s = w / 720f

        // Pipe bend body (horizontal inlet, 45° upward reducing outlet)
        val bendPath = Path().apply {
            moveTo(110f * s, 148f * s)
            lineTo(295f * s, 148f * s)
            quadraticTo(375f * s, 148f * s, 435f * s, 90f * s)
            lineTo(500f * s, 32f * s)
            lineTo(534f * s, 68f * s)
            lineTo(476f * s, 128f * s)
            quadraticTo(410f * s, 210f * s, 295f * s, 210f * s)
            lineTo(110f * s, 210f * s)
            close()
        }
        drawPath(bendPath, HydroContainer)
        drawPath(bendPath, NavyPrimary, style = Stroke(3.6f * s))

        // Inlet pressure force & velocity
        drawArrow(Offset(26f * s, 179f * s), Offset(104f * s, 179f * s), NavyPrimary, 4f * s, 14f * s)
        // Outlet pressure force (inward compressive)
        drawArrow(Offset(586f * s, 16f * s), Offset(522f * s, 50f * s), ForceVectorColor, 3.8f * s, 13f * s)
        // Outlet velocity vector (outward along 45°)
        drawArrow(Offset(505f * s, 58f * s), Offset(580f * s, 0f * s + 10f * s), VelocityColor, 3.6f * s, 12f * s)

        // Resultant force components exerted BY fluid ON bend (originating at bend elbow)
        val ox = 412f * s
        val oy = 175f * s
        drawArrow(Offset(ox, oy), Offset(ox + 150f * s, oy), NavyPrimary, 3.8f * s, 13f * s) // Fx
        drawArrow(Offset(ox, oy), Offset(ox, oy + 52f * s), HydroAccent, 3.6f * s, 12f * s) // Fy
        drawArrow(Offset(ox, oy), Offset(ox + 146f * s, oy + 50f * s), ForceVectorColor, 4.2f * s, 15f * s) // FR

        // Horizontal reference for angle theta
        drawLine(SlateMuted, Offset(295f * s, 179f * s), Offset(605f * s, 179f * s), 1.6f * s, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))
        drawLine(SlateMuted, Offset(415f * s, 132f * s), Offset(500f * s, 56f * s), 1.6f * s, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))

        drawContext.canvas.nativeCanvas.apply {
            drawText("p₁A₁, V₁", 66f * s, 160f * s, makeTextPaint(NavyPrimary, 21f * s, true))
            drawText("Sec (1) d₁", 205f * s, 136f * s, makeTextPaint(NavyPrimary, 19f * s, true))
            drawText("V₂ (out)", 628f * s, 26f * s, makeTextPaint(VelocityColor, 19f * s, true))
            drawText("p₂A₂ (in)", 620f * s, 72f * s, makeTextPaint(ForceVectorColor, 19f * s, true))
            drawText("θ = 45°", 458f * s, 156f * s, makeTextPaint(NavyPrimary, 20f * s, true))
            drawText("Fx →", ox + 178f * s, oy + 6f * s, makeTextPaint(NavyPrimary, 21f * s, true))
            drawText("Fy ↓", ox - 32f * s, oy + 50f * s, makeTextPaint(HydroAccent, 21f * s, true))
            drawText("FR (on bend)", ox + 185f * s, oy + 56f * s, makeTextPaint(ForceVectorColor, 21f * s, true))
            drawText("α", ox + 86f * s, oy + 22f * s, makeTextPaint(ForceVectorColor, 19f * s, true))
        }
    }
}

@Composable
fun FlowNetDiagram(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(220.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(SlateSurface)
            .border(1.dp, SlateBorder, RoundedCornerShape(8.dp))
    ) {
        val w = size.width
        val h = size.height
        val s = w / 720f

        // Converging channel boundary streamlines (ψ = C)
        val nStream = 5
        for (i in 0..nStream) {
            val frac = i.toFloat() / nStream
            val yLeft = 30f * s + frac * 155f * s
            val yRight = 68f * s + frac * 78f * s
            val p = Path().apply {
                moveTo(56f * s, yLeft)
                cubicTo(w * 0.42f, yLeft, w * 0.56f, yRight, w - 56f * s, yRight)
            }
            drawPath(
                p,
                color = if (i == 0 || i == nStream) NavyPrimary else StreamlineColor,
                style = Stroke(width = if (i == 0 || i == nStream) 3.8f * s else 2.4f * s)
            )
            if (i in 1..4) {
                drawArrow(Offset(w - 115f * s, yRight), Offset(w - 75f * s, yRight), StreamlineColor, 2.2f * s, 9f * s)
            }
        }

        // Orthogonal equipotential curves (φ = C) intersecting at 90°
        val eqXs = listOf(120f, 200f, 280f, 355f, 420f, 480f, 540f, 600f)
        eqXs.forEachIndexed { idx, xBase ->
            val x = xBase * s
            val t = idx.toFloat() / (eqXs.size - 1)
            val yTop = 30f * s + (t * t) * 38f * s
            val yBot = 185f * s - (t * t) * 39f * s
            val bow = if (idx in 2..5) 14f * s else 4f * s
            val ep = Path().apply {
                moveTo(x, yTop)
                quadraticTo(x + bow, (yTop + yBot) / 2, x, yBot)
            }
            drawPath(
                ep,
                color = EquipotentialColor,
                style = Stroke(width = 2.2f * s, pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
            )
        }

        // Highlight one 90° orthogonality square marker
        val mx = 280f * s
        val my = 107f * s
        drawRoundRect(
            color = ForceVectorColor,
            topLeft = Offset(mx + 2f * s, my - 12f * s),
            size = Size(12f * s, 12f * s),
            cornerRadius = CornerRadius(1f),
            style = Stroke(2.2f * s)
        )

        drawContext.canvas.nativeCanvas.apply {
            drawText("Streamlines (ψ = C) — solid blue", 195f * s, h - 10f * s, makeTextPaint(StreamlineColor, 18f * s, true))
            drawText("Equipotential (φ = C) — dashed violet", 515f * s, h - 10f * s, makeTextPaint(EquipotentialColor, 18f * s, true))
            drawText("90°", mx + 24f * s, my - 14f * s, makeTextPaint(ForceVectorColor, 18f * s, true))
            drawText("Lower V, Higher p", 130f * s, 20f * s, makeTextPaint(NavyPrimary, 17f * s, true))
            drawText("Higher V, Lower p →", 560f * s, 56f * s, makeTextPaint(VelocityColor, 18f * s, true))
        }
    }
}
